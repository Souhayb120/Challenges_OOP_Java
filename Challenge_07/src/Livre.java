import java.util.ArrayList;
import java.util.List;

public class Livre {
    private int id;
    private String titre;
    private List<Auteur> auteurs;
    static private int countid = 1;

    public Livre(String titre){
        this.id = countid++;
        this.titre = titre;
        this.auteurs = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public List<Auteur> getAuteurs() {
        return auteurs;
    }

    public void setAuteurs(List<Auteur> auteurs) {
        this.auteurs = auteurs;
    }

    public void ajouterAuteur(Auteur a){
        this.auteurs.add(a);
        System.out.println("auteur " + a.getNom() + " added successfullly to the book " + this.titre);
    }

    public void afficheAuteurs(){
        if(auteurs.size() > 0){

            for(Auteur auteur : auteurs){
                System.out.println(auteur.getNom());
            }
        }else{
            System.out.println("NO auteurs");
        }

    }

}
