import java.util.ArrayList;
import java.util.List;
public class Instructor {
    static int count = 0;
    private int id;
    private String nom;
    private String specialisation;
    List<Cours> coursEnseignes;

            public Instructor( String nomInstructor , String specialisationInstructor){
        id = count++;
        nom = nomInstructor;
        specialisation = specialisationInstructor;
        coursEnseignes = new ArrayList<>();
            }

            public int getId(){
        return id;
            }
            public void setId(int id){
        this.id = id;
            }

            public String getNom(){
        return nom;
            }

            public void setNom(String nom){
        this.nom = nom;
            }
            public String getSpecialisation(){
            return specialisation;
            }
            public void setSpecialisation(String specialisation){
            this.specialisation = specialisation;
            }

    public void ajouterCours(Cours c){
                this.coursEnseignes.add(c);
    }


    @Override
    public String toString() {
        return "Instructor{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", specialisation='" + specialisation + '\'' +
                ", coursEnseignes=" + coursEnseignes +
                '}';
    }
}
