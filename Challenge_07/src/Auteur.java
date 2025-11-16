import java.util.ArrayList;
import java.util.List;

public class Auteur {
    private int id;
    private String nom;
    private List<Livre> livreEcrits;
    static private int count = 1;

    public Auteur(String nom){
        this.id = count++;
        this.nom = nom;
        this.livreEcrits = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Livre> getLivreEcrits() {
        return livreEcrits;
    }

    public void setLivreEcrits(List<Livre> livreEcrits) {
        this.livreEcrits = livreEcrits;
    }

    public void ajouterLivre(Livre l){
        this.livreEcrits.add(l);
        System.out.println("book " + l.getTitre() + " added successfullly to the the auteur " + this.nom);
    }

public void afficheBooks(){
        if(livreEcrits.size() > 0){
            System.out.println("books written by " + this.nom + " are :");
            for(Livre livre : livreEcrits){
                System.out.println(livre.getId() + " " + livre.getTitre());
            }
        }else{
            System.out.println("NO books written by " + this.nom + " Currently !!");
        }

}
}
