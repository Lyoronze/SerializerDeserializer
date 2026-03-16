package com.company.jsonlib;
import com.company.jsonlib.instrospectors.DesrialisationIntrospector;
import com.company.jsonlib.instrospectors.Introspector;
import com.company.jsonlib.instrospectors.SerialisationIntrospector;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.StringTokenizer;

public class JsonTool {
    //Permettra d'éviter d'analyser un type 2x.
    // stocker ici les type rencontrés
    private HashMap<Class<?>, Introspector> introspectorHashMap = new HashMap<>();

    public JsonTool(){
        introspectorHashMap = new HashMap<>();
    }
    // serialisation : Object Java -> String JSON
    public String toJson(Object o) {
        if (o == null) return "null";

        //Permet d'analyser une classe une seule fois par reflexion pour améliorer les performances
        Class<?> type = o.getClass();
        Introspector enCache = introspectorHashMap.get(type); // encache permet de savoir si la classe a déjà était "analysé"
        SerialisationIntrospector serialisationIntrospector;
        // Si pas en cache => créer + cacher
        if (!(enCache instanceof SerialisationIntrospector)) {
            serialisationIntrospector = new SerialisationIntrospector(o);
            introspectorHashMap.put(type, serialisationIntrospector); // <-- FIX
        } else {
            serialisationIntrospector = (SerialisationIntrospector) enCache;
        }

        return serialisationIntrospector.toJson(o);
    }

    /***
    Lire sur java tokenizer
    https://www.geeksforgeeks.org/stringtokenizer-class-in-java/
     ***/
    // Deserialisation sTRING JSON -> object java
    public <T> T toDTO(String jsonString, Class<T> toType){
        // même idée mais avec DesrialisationIntrospector
        StringTokenizer tokenizer = new StringTokenizer(jsonString, " ;,:{}");
        if(!tokenizer.hasMoreTokens()){
            return null;
        }
        //encache = reutiliser l'analyse du type
        Introspector enCache = introspectorHashMap.get(toType);
        DesrialisationIntrospector desrialisationIntrospector;
        try {
            if (enCache == null || !(enCache instanceof DesrialisationIntrospector)){
                T yes = toType.getDeclaredConstructor().newInstance();
                desrialisationIntrospector = new DesrialisationIntrospector(yes);
                introspectorHashMap.put(toType, desrialisationIntrospector);
            } else {
                desrialisationIntrospector = (DesrialisationIntrospector) enCache;// réutilise l'analyse existante
            }
            return desrialisationIntrospector.toDTO(jsonString, toType); //Deserialisation base sur le cache
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
