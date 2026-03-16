package com.company.jsonlib.instrospectors;

import com.company.jsonlib.fields.FieldInfo;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
// reconstruit un DTO depuis un JSON
public class DesrialisationIntrospector  extends Introspector  {

    public DesrialisationIntrospector(Object instance){
        //si on te passe une Class alors dtoType = cette Class
        if(instance instanceof Class<?> c){
            dtoType = c;
        } else { // sinon instance est un vrai objet dto
            dtoType = instance.getClass();
        }
        analyzeDtoType();
    }

    public<T> T toDTO(String json, Class<T> dtoType){
        try{
            Constructor<T> constructor = dtoType.getDeclaredConstructor();
            constructor.setAccessible(true);
            T instance = constructor.newInstance();

            String clean = json == null ? "" : json.trim();

            //enleve les accolades du json objet
            if (clean.startsWith("{")) clean = clean.substring(1);
            if (clean.endsWith("}")) clean = clean.substring(0, clean.length() - 1);
            clean = clean.trim();

            //decouepe les paires clé:valeur sinon les virgules font des betises
            List<String> pairs = clean.isEmpty() ? List.of() : splitTopLevel(clean);

            for (String token : pairs) {
                String[] pair = token.split(":", 2);
                if (pair.length != 2) continue;

                //nettoyage clé: on enlève guillemets + on protège contre une accolade résiduelle
                String rawKey = pair[0].trim();
                if (rawKey.startsWith("{")) rawKey = rawKey.substring(1).trim(); // sécurité
                String key = unquote(pair[0].trim());

                String value = pair[1].trim();
                FieldInfo fi = findFieldInfo(key);
                if (fi == null) {
                    continue;
                }
                //si valeur est objet ou tableau on passe brut au fiedlinfo
                if(value.startsWith("{")||value.startsWith("[")) {
                    fi.fillField(instance, value);
                }else {
                    Object o = parseValue(value);
                    fi.fillField(instance, o);
                }
            }
            return instance;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    //split sur les virgules au niveau 0
    private List<String> splitTopLevel(String s) {
        List<String> res = new ArrayList<>();
        StringBuilder cur = new StringBuilder();

        boolean inString = false;
        int brace = 0, bracket = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '"' && (i == 0 || s.charAt(i - 1) != '\\')) {
                inString = !inString;
            }

            if (!inString) {
                if (c == '{') brace++;
                else if (c == '}') brace--;
                else if (c == '[') bracket++;
                else if (c == ']') bracket--;
                else if (c == ',' && brace == 0 && bracket == 0) {
                    res.add(cur.toString().trim());
                    cur.setLength(0);
                    continue;
                }
            }
            cur.append(c);
        }

        if (cur.length() > 0) res.add(cur.toString().trim());
        return res;
    }

    //cherche dans simple object et collections
    private FieldInfo findFieldInfo(String name) {
        for (FieldInfo f : simpleFields){ //cherche dans les champs simple
            if (f.getName().equals(name)) return f;
        }
        for (FieldInfo f : objectFields){ //cherche aussi dans les cahmps objet
            if (f.getName().equals(name)) return f;
        }
        for (FieldInfo f : collectionFields){ //pour les collections
            if (f.getName().equals(name)) return f;
        }
        return null;
    }

    //parse silmple: null bool number et string
    private Object parseValue(String value) {
        value = value.trim();

        if(value.equals("null")) return null;

        if (value.startsWith("\"") && value.endsWith("\"")) {
            return unquote(value);
        }
        //bool JSON
            if (value.equalsIgnoreCase("true") || value.equalsIgnoreCase("false")) {
                return Boolean.parseBoolean(value);
            }
        //pour les nombre JSON long/double
        try{
            if(value.contains(".")) return Double.parseDouble(value);
            return Long.parseLong(value);
        } catch (NumberFormatException e){
            return value;
        }
    }

    private String unquote(String s) {
        if (s.startsWith("\"") && s.endsWith("\"")) {
            return s.substring(1, s.length()-1)
                    .replace("\\\"","\"")
                    .replace("\\\\'", "\\");
        }
        return s;
    }
}
