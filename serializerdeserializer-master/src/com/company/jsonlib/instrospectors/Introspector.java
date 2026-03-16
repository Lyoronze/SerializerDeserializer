package com.company.jsonlib.instrospectors;

import com.company.jsonlib.annotations.Ignore;
import com.company.jsonlib.fields.CollectionTypeFieldInfo;
import com.company.jsonlib.fields.FieldInfo;
import com.company.jsonlib.fields.ObjectTypeFieldInfo;
import com.company.jsonlib.fields.SimpleTypeFieldInfo;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

//analyse un type DTO par relfexion

public class Introspector  {
    protected Class<?> dtoType;
    protected List<FieldInfo> simpleFields = new ArrayList<>();
    protected List<FieldInfo> objectFields = new ArrayList<>();
    protected List<FieldInfo> collectionFields = new ArrayList<>();

    public Introspector() {}
    public Introspector(Class<?> dtoType) {
        this.dtoType = dtoType;
        analyzeDtoType();
    }

    public Class<?> getDtoType() {
        return dtoType;
    }

    // analyse la classe et superclasse et classifie les champs
    protected void analyzeDtoType(){
        Class<?> current = dtoType;
        while(current != null && current != Object.class){
            for (Field f : current.getDeclaredFields()){
                //les champs ignoré sont exclu en serialisation et deserialisation
                // continue pour prochaine ittération
                if (f.getAnnotation(Ignore.class)!= null) continue;
                Class<?> ft = f.getType();
                if (isCollectionType(ft)){
                    collectionFields.add(new CollectionTypeFieldInfo(f));
                } else if (isSimpleType(ft)) {
                    simpleFields.add(new SimpleTypeFieldInfo(f));
                } else {
                    objectFields.add(new ObjectTypeFieldInfo(f));
                }
            }
            current = current.getSuperclass();
        }
    }

    private boolean isSimpleType(Class<?> f) {
        //permet de retourner si classe "simple" dans notre contexte
        return f.isPrimitive()
                || f == String.class
                || Number.class.isAssignableFrom(f)
                || f == Boolean.class
                || f == Character.class
                || f.isEnum();
    }

    private boolean isCollectionType(Class<?> f) {
        return f.isArray() || Collection.class.isAssignableFrom(f);
    }
}
