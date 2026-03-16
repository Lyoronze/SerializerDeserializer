package com.company.test;


import com.company.jsonlib.annotations.FieldName;
import com.company.jsonlib.annotations.Ignore;

import java.util.ArrayList;
import java.util.List;

// Completer
public class StudentDTO {
    @FieldName(override = "id")
    private int id;
    @FieldName(override = "prenom")
    private String firsName;
    @FieldName(override = "nom")
    private String lastName;
    @FieldName(override = "age")
    private int age;
    @FieldName(override = "sexe")
    private String gender;
    @FieldName(override = "coursInscrits")
    private List<CoursDTO> inscriptions;

    //rajout de code permanent pour faire des test
    @Ignore
    private String codePermanent;

    public StudentDTO() {
        this.inscriptions = new ArrayList<>();
    } //Pour la création de nouvelle instance -MG
    public StudentDTO(int id, String firsName, String lastName, int age, String gender, List<CoursDTO> inscriptions, String codePermanent) {
        this.id = id;
        this.firsName = firsName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.inscriptions = inscriptions;
        this.codePermanent = codePermanent;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getFirsName() {
        return firsName;
    }
    public void setFirsName(String firsName) {
        this.firsName = firsName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public List<CoursDTO> getInscriptions() {
        return inscriptions;
    }
    public void setInscriptions(List<CoursDTO> inscriptions) {
        this.inscriptions=inscriptions;
    }
    public String getCodePermanent() {
        return codePermanent;
    }
    public void setCodePermanent(String codePermanent) {
        this.codePermanent = codePermanent;
    }

}
