import java.util.ArrayList;
import java.util.List;

public class Bibliotheque {
    private String nom;
    private List<Livres> livresList;

    public Bibliotheque(String nom){
        this.nom = nom;
        this.livresList = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Livres> getLivresList() {
        return livresList;
    }

    public void setLivresList(List<Livres> livresList) {
        this.livresList = livresList;
    }

    public void ajouterLivre(Livres l){
        this.livresList.add(l);
    }

    public void deleteBook(Livres l){
        this.livresList.remove(l);
        System.out.println("book id " + l.getId() + " " +l.getTitre() + " has removed successfully !!");
    }

    public void afficherLivres(){
        if(livresList.size() > 0){
            System.out.println("bibleotique availble books : ");
        for(Livres livres : livresList){
                System.out.println(livres.getId() + " titre : " + livres.getTitre() + " by " + livres.getAuteur() + " isbn " + livres.getIsbn());
            }


        }else{
            System.out.println("not availble books right now !! ");
        }

    }



}
