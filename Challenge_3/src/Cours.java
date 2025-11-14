import java.util.ArrayList;
import java.util.List;
public class Cours {
    private int id;
    private String titre;
    List<Etudiant> inscrits;

    public Cours(String titre){
        this.titre = titre;
        inscrits = new ArrayList<>();
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }
   public void ajouterEtudiant(Etudiant e){
        inscrits.add(e);
   }

    @Override
    public String toString() {
        return "Cours{" +
                "titre='" + titre + '\'' +
                ", inscrits=" + inscrits +
                '}';
    }
}
