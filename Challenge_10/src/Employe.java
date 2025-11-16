import java.util.ArrayList;
import java.util.List;

public class Employe {
    private String nom;
    private List<Projet> projets;


    public Employe(String nom){
        this.nom = nom;
    this.projets = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Projet> getProjets() {
        return projets;
    }

    public void setProjets(List<Projet> projets) {
        this.projets = projets;
    }

    void ajouterProjet(Projet p){

            this.projets.add(p);
            System.out.println(p + " project has assigned successfully to " + this.nom);



    }

    @Override
    public String toString() {
        return "Employe{" +
                "nom='" + nom + '\'' +
                ", projets=" + projets +
                '}';
    }
}
