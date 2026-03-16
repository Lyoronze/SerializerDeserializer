package com.company.jsonlib.fields;

import com.company.jsonlib.instrospectors.DesrialisationIntrospector;
import com.company.jsonlib.instrospectors.SerialisationIntrospector;
import java.lang.reflect.Field;

public class ObjectTypeFieldInfo extends FieldInfo {

    private SerialisationIntrospector reflector;
    private Field field;

    //champ de type objet DTO

    public ObjectTypeFieldInfo(Field field) {
        super(field);
    }

    @Override
    public void fillField(Object instance, Object value) {
        if(isIgnored()||value==null) return;
        String raw = value.toString().trim();
        if(!raw.startsWith("{"))return; //n'est pas un jSON si ne commence pas par accolade
        try {
            Class<?> fieldType = field.getType();
            //on reconstruit l'objet imbrique
            DesrialisationIntrospector desrialisationIntrospector = new DesrialisationIntrospector(fieldType);
            Object object = desrialisationIntrospector.toDTO(raw,fieldType);
            field.set(instance, object);
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toJson(Object instance) {
        if (isIgnored()) return null;
        Object value = getValue(instance);
        if (value == null) return null;
        if(reflector==null||reflector.getDtoType()!=value.getClass()){
            reflector = new SerialisationIntrospector(value);
        }
        return '"' + name + "\":" + reflector.toJson(value);
    }
}
