import java.lang.reflect.Array;
import java.util.ArrayList;

public class Cours {
    private int courseId;
    private String titre;
    private String description;
    private String instructeur;
    private ArrayList<Etudiant> etudiants;

    public Cours() {
        this.titre = titre;
        this.description = description;
        this.instructeur = instructeur;

    }
    public int getCourseId() {
        return courseId;
    }
    public String getTitre() {
        return titre;
    }
    }