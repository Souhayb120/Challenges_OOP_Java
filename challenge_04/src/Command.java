import java.util.ArrayList;
import java.util.List;

public class Command {
    private int id;
    private List<Produit> produitList;
    static int count = 1;

    public Command(){
        this.id = count++;
        this.produitList = new ArrayList<>();
    }



    public void ajouterProduit(Produit p){
        this.produitList.add(p);
    }

    public int CalculerTotal(){
        return produitList.size();
    }

    @Override
    public String toString() {
        return "Command{" +
                "id=" + id +
                ", produitList=" + produitList +
                "'total produit = " + CalculerTotal();
    }
}
