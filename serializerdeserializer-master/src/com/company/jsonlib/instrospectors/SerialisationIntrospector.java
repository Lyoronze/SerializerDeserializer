package com.company.jsonlib.instrospectors;

import com.company.jsonlib.fields.FieldInfo;
import java.util.List;

public class SerialisationIntrospector extends Introspector {

    //serialiser un objet en JSON en s'appuyant sur la structure analysé
    // constructeur classique qui analyse depuis une instance
    public SerialisationIntrospector(Object instance){
        this.dtoType = instance.getClass();
        analyzeDtoType();
    }

    public String toJson(Object instance) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");

        // concaténer tous les morceaux JSON produits par les FieldInfo
        boolean first = true;
        //champs simples
        first = append(sb, instance, simpleFields, first);
        //champs objets
        first = append(sb, instance, objectFields, first);
        //champs collection et tableaux
        append(sb, instance, collectionFields, first);

        sb.append("}");
        return sb.toString();
    }
    public boolean append(StringBuilder sb, Object instance, List<FieldInfo> fields, boolean first){
        //passe chaque field de fields
        for (FieldInfo fi : fields) {
            String part = fi.toJson(instance);
            if (part == null) continue; //saute si null/vide
            if (!first) sb.append(","); //Si premier, pas de virgule avant
            sb.append(part); //ajoute contenu
            first = false;
        }
        return first;
    }
}
