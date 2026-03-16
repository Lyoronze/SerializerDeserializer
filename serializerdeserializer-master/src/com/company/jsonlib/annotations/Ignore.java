package com.company.jsonlib.annotations;
import java.lang.annotation.*;
/**
 Cette annotation sert à ignorer un champ d'un DTO
 lors de la sérialisation et la dé-sérialisation.
 **/
@Target(ElementType.FIELD) //S'applique aux champs
@Retention(RetentionPolicy.RUNTIME) //Nous voulons l'avoir à l'exec du code
public @interface Ignore {
    //boolean ignorer() default true;
}
