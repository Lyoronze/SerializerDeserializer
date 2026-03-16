package com.company.test;

import com.company.jsonlib.JsonTool;
import java.util.ArrayList;
import java.util.List;

// Completer
public class MainClass {


    public static void main(String[] args) {

        // ====== Cours ====== //

        CoursDTO coursProWeb = new CoursDTO(
                "INF1001",
                "Cours de programmation web",
                "Permettre à l'étudiant de s'initier aux concepts du Web..",
                30);

        CoursDTO coursIntroProObjet = new CoursDTO(
                "INF1002",
                "Introduction à la programmation objet",
                "Permettre à l'étudiant de se familiariser avec l'informatique...",
                35);

        CoursDTO coursStructDonnee= new CoursDTO(
                "INF1004",
                "Structures de données et algorithmes",
                "Permettre à l'étudiant de se familiariser avec les..",
                40);

        CoursDTO coursBdd = new CoursDTO(
                "SMI1001",
                " Bases de données I",
                "Le cours vise à donner une solide introduction tant..",
                80);

        CoursDTO coursLogiqueEtEnsemble = new CoursDTO(
                "ALG1001",
                "Logiques et Ensembles",
                "S'initier aux concepts de base des mathématiques act..",
                25);

        CoursDTO coursAnalyse = new CoursDTO(
                "MAP1003",
                "Analyse numérique",
                "Familiariser l'étudiant avec les méthodes numériques, les él..",
                45);

        CoursDTO coursMathAppli1 = new CoursDTO(
                "MAP1006",
                "Mathématiques appliquées I",
                "Transmettre à l'étudiant les bases de l'algèbre matricielle, l'introduire aux méthodes nu..",
                30);

        CoursDTO coursMathAppli2 = new CoursDTO(
                "MAP1007",
                "Mathématiques appliquées II",
                "Acquisition de notions fondamentales sur les fonctions à plusi..",
                35);

        // ====== List de Cours ====== //

        List<CoursDTO> listCoursDeMath = new ArrayList<>();
        listCoursDeMath.add(coursAnalyse);
        listCoursDeMath.add(coursMathAppli2);
        listCoursDeMath.add(coursLogiqueEtEnsemble);
        listCoursDeMath.add(coursMathAppli1);

        List<CoursDTO> listCoursDeInformatique = new ArrayList<>();
        listCoursDeInformatique.add(coursBdd);
        listCoursDeInformatique.add(coursStructDonnee);
        listCoursDeInformatique.add(coursProWeb);
        listCoursDeInformatique.add(coursIntroProObjet);

        // ====== Tableau de list ====== //

        CoursDTO[] coursDuProgrammeDeMath = new CoursDTO[]{coursAnalyse, coursMathAppli2, coursMathAppli1, coursLogiqueEtEnsemble};
        CoursDTO[] coursDuProgrammeDeInformatique = new CoursDTO[]{coursBdd, coursStructDonnee, coursProWeb, coursIntroProObjet};

        // ====== Programme ====== //

        ProgramDTO programInformatique = new ProgramDTO(
                "Baccalauréat en informatique",
                "7833",
                1,
                true,
                coursDuProgrammeDeInformatique);

        ProgramDTO programMathematique = new ProgramDTO(
                "Baccalauréat en mathématiques",
                "7721",
                2,
                false,
                coursDuProgrammeDeMath);

        // ====== Etudiant ====== //

        StudentDTO yacine = new StudentDTO(
                1,
                "Yacine",
                "HAMMOUCHE",
                27,
                "Mâle",
                listCoursDeMath,
                "HAMY976893021");

        StudentDTO marc_andre = new StudentDTO(
                2,
                "Marc_andre",
                "Grétry",
                23,
                "Mâle",
                listCoursDeInformatique,
                "GREM43784343232");

        JsonTool tool = new JsonTool();

        // ====== Serialisation ====== //

        String jsonStudent = tool.toJson(marc_andre);
        System.out.println("ETUDIANT JSON=" + jsonStudent);

        String jsonProgram = tool.toJson(programInformatique);
        System.out.println("PROGRAMME JSON=" + jsonProgram);

        // ====== Désérialisation ====== //

        StudentDTO deserialisationStudent = tool.toDTO(jsonStudent, StudentDTO.class);
        ProgramDTO deserialisationProgram = tool.toDTO(jsonProgram, ProgramDTO.class);
        System.out.println("Deserialisation faite pour: " + tool.toJson(deserialisationStudent));
        System.out.println("Deserialisation faite pour: " + tool.toJson(deserialisationProgram));
    }
}
