package com.company.test;

import com.company.jsonlib.annotations.FieldName;

// Completer
public class ProgramDTO {
    @FieldName(override = "nom")
    private String name;
    @FieldName(override = "code")
    private String code;
    @FieldName(override = "domaine") //Qu'est ce qu'un domaine en integer ?
    private int domain;
    @FieldName(override = "limite")
    private boolean limited;
    @FieldName(override = "coursProgramme")
    private CoursDTO[] composition;

    public ProgramDTO() {} //Pour la création de nouvelle instance -MG
    public ProgramDTO(String name, String code, int domain, boolean limited, CoursDTO[] composition) {
        this.name = name;
        this.code = code;
        this.domain = domain;
        this.limited = limited;
        this.composition = composition;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public int getDomain() {
        return domain;
    }
    public void setDomain(int domain) {
        this.domain = domain;
    }
    public boolean isLimited() {
        return limited;
    }
    public void setLimited(boolean limited) {
        this.limited = limited;
    }
    public CoursDTO[] getComposition() {
        return composition;
    }
    public void setComposition(CoursDTO[] composition) {
        this.composition = composition;
    }
}
