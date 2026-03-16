package com.company.test;

import com.company.jsonlib.annotations.FieldName;

// Completer
public class CoursDTO {
    //Crée les variables avec les annotations pour la nommenclature en JSON
    @FieldName(override = "code")
    private String code;
    @FieldName(override = "nom")
    private String name;
    @FieldName(override = "description")
    private String description;
    @FieldName(override = "nbMaxEtudiants")
    private int maxStudents;

    public CoursDTO() {} //Pour la création de nouvelle instance -MG
    public CoursDTO(String code, String name, String description, int maxStudents) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.maxStudents = maxStudents;
    }

    // Getteurs et setteurs
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public int getMaxStudents() {
        return maxStudents;
    }
    public void setMaxStudents(int maxStudents) {
        this.maxStudents = maxStudents;
    }

}
