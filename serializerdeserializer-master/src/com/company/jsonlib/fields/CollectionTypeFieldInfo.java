package com.company.jsonlib.fields;

import com.company.jsonlib.instrospectors.DesrialisationIntrospector;
import com.company.jsonlib.instrospectors.SerialisationIntrospector;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

//champ de tupe collection list set ou tableau
public class CollectionTypeFieldInfo extends FieldInfo {
    private SerialisationIntrospector reflector; // may be null for simple types


    public CollectionTypeFieldInfo(Field field) {
        super(field);
    }

    @Override
    public void fillField(Object instance, Object value) {
        if (isIgnored() || value == null) return;

            String mot = value.toString().trim();

            //pour les tableau JSON on deserialise
            if (!mot.startsWith("[") || !mot.endsWith("]")) {
                return;
            }

            //On eneleve []
            String inside = mot.substring(1, mot.length() - 1).trim();

            //determine le type des element
            Class<?> elementType = resolveElementType();

            //on parse les elements json
            List<String> elements = inside.isEmpty()
                    ? List.of()
                    : splitTopLevelElements(inside);

            //on construi une liste d'objet
            List<Object> parse = new ArrayList<>(elements.size());

            for (String element : elements) {
                String e = element.trim();
                //null JSON
                if (e.equals("null") || e.isEmpty()) {
                    parse.add(null);
                    continue;
                    //objet DTO dans un tableau
                } else if (e.startsWith("{")) {
                    DesrialisationIntrospector desrialisationIntrospector = new DesrialisationIntrospector(elementType);
                    Object o = desrialisationIntrospector.toDTO(e, elementType);
                    parse.add(o);
                    continue;
                }
                parse.add(e);
            }
            try {
                Class<?> fieldType = field.getType();

                //champ tableau on construit un vrai tableau
                if (fieldType.isArray()) {
                    Class<?> componentType = fieldType.getComponentType();
                    Object array = Array.newInstance(componentType, parse.size());
                    for (int i = 0; i < parse.size(); i++) {
                        Array.set(array, i, parse.get(i));
                    }
                    field.set(instance, array);
                    return;
                }
                // champ collection on inject une arraylist
                else if (Collection.class.isAssignableFrom(fieldType)) {
                    ArrayList<Object> list = new ArrayList<>(parse);
                    field.set(instance, list);
                    return;
                }
                // fallback (ne devrait pas arriver)
                field.set(instance, parse);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

    @Override
    public String toJson(Object instance) {
        if (isIgnored()){
            return null;
        }
        Object object = getValue(instance);
        if (object == null) {
            return null;
        }
        StringBuilder builder = new StringBuilder();
        builder.append("\"").append(name).append("\":[");
        boolean first = true;

        //tableau
        if (object.getClass().isArray()){ // si array
            int length = Array.getLength(object);
            for (int i = 0; i < length; i++) {
                Object element = Array.get(object, i);
                if (!first) builder.append(",");
                builder.append(elementToJson(element));
                first = false;
            }
        }
        //collection
        else if (object instanceof Collection) { // si collection
            for (Object element : (Collection<?>) object) {
                if (!first) builder.append(",");
                builder.append(elementToJson(element));
                first = false;
            }
        } else{ //ni array ni collection
            builder.append(elementToJson(object));
        }
        builder.append("]");
        return builder.toString();
    }

    private String elementToJson(Object o) {
        // un null dans un tableau doit etre ecrit "null"
        if (o==null) return null;
        Class<?> t = o.getClass();
        //type simple = valeurs json direct
        if (t == String.class || t == Character.class || t.isEnum()){
            return "\"" + escape(o.toString()) + "\"";
        }
        if (Number.class.isAssignableFrom(t) || t == Boolean.class || t.isPrimitive()){
            return o.toString();
        }
        // object DTO = utilisation du relflector
        if(reflector==null||reflector.getDtoType()!=o.getClass()){
            reflector = new SerialisationIntrospector(o);
        }
        return reflector.toJson(o);
    }

    private String escape(String s){
        return s.replace("\\","\\\\").replace("\"","\\\"");
    }

    protected Object getValue(Object instance) {
        try{
            return field.get(instance);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    public String getName(){
        return name;
    }

    //determine si le type element d'une liste ou d'un talbeau
    private Class<?> resolveElementType() {
        Class<?> ft = field.getType();

        // cas tableau : CoursDTO[]
        if (ft.isArray()) {
            return ft.getComponentType();
        }

        // cas List<CoursDTO>
        Type t = field.getGenericType();
        if (t instanceof ParameterizedType) {
            Type[] args = ((ParameterizedType) t).getActualTypeArguments();
            if (args.length == 1 && args[0] instanceof Class<?>) {
                return (Class<?>) args[0];
            }
        }

        return Object.class;
    }


    private List<String> splitTopLevelElements(String s) {
        List<String> res = new ArrayList<>();
        StringBuilder cur = new StringBuilder();

        boolean inString = false;
        int brace = 0, bracket = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '"' && (i == 0 || s.charAt(i - 1) != '\\')) inString = !inString;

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
}

