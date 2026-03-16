package com.company.jsonlib.fields;

import java.lang.reflect.Field;
/**
 *  gere les champs de type simple.
 * */
public class SimpleTypeFieldInfo extends FieldInfo {
    public SimpleTypeFieldInfo(Field field){
        super(field);
    }

    @Override
    public void fillField(Object instance, Object value) {
        if (isIgnored()) return;
        try {
            Class<?> t = field.getType();

            if(value==null){
                field.set(instance, null);
                return;
            }
            if(t==String.class){
                field.set(instance, value.toString());
            } else if (t==int.class || t==Integer.class) {
                field.set(instance, Integer.parseInt(value.toString()));
            }else if (t==long.class || t==Long.class) {
                field.set(instance, Long.parseLong(value.toString()));
            }else if (t==boolean.class || t==Boolean.class) {
                field.set(instance, Boolean.parseBoolean(value.toString()));
            }else if (t==double.class || t==Double.class) {
                field.set(instance, Double.parseDouble(value.toString()));
            }else if (t==float.class || t==Float.class) {
                field.set(instance, Float.parseFloat(value.toString()));
            }else {
                field.set(instance,value);
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toJson(Object instance) {
        if (isIgnored()) return null;
        try {
            Object value = field.get(instance);
            if (value == null) {
                return null; // on n'écrit pas les champs null
            }
            Class<?> t = field.getType();
            StringBuilder sb = new StringBuilder();
            sb.append('"').append(name).append('"').append(':');

            if (t == String.class || t == Character.class || t == char.class || t.isEnum()) {
                sb.append('"').append(escape(value.toString())).append('"');
            } else {
                // nombre, primitive ..
                sb.append(' ').append(value.toString()).append(' ');
            }
            return sb.toString();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    private String escape(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
