package com.company.jsonlib.fields;

import com.company.jsonlib.annotations.FieldName;
import com.company.jsonlib.annotations.Ignore;
import java.lang.reflect.Field;


public abstract class FieldInfo {

    protected String name;
    protected FieldName overrideAnnotation;
    protected Ignore ignoredAnnotation;
    protected Field field;

    public FieldInfo(Field field){
        this.field = field;
        this.field.setAccessible(true);
        this.overrideAnnotation = field.getAnnotation(FieldName.class);
        this.ignoredAnnotation = field.getAnnotation(Ignore.class);

        //si @fieldname est présent, alors on utilise l'alias JSON
        this.name = (overrideAnnotation!= null)
                ? overrideAnnotation.override() //prends annotation
                : field.getName(); //prends nom du champ
    }

    public String getName() {
        return name;
    }
    public boolean isIgnored() {
        return ignoredAnnotation != null;
    }
    public Field getField() {
        return field;
    }

    protected Object getValue(Object instance) {
        try{
            return field.get(instance);
        }catch(IllegalAccessException e){
            throw new RuntimeException(e);
        }
    }
    
    public   abstract void fillField(Object instance, Object value) ;

    public abstract  String toJson(Object instance);


}
