import java.util.ArrayList;
import java.util.List;
public class Facture {
    static private int count = 1;
    private int id;
   private List<Paiment> paiements;


    public Facture(){
        this.id = count++;
        this.paiements = new ArrayList<>();
    }

    public List<Paiment> getPaiements() {
        return paiements;
    }

    public void setPaiements(List<Paiment> paiements) {
        this.paiements = paiements;
    }

    void ajouterPaiement(Paiment p){
        this.paiements.add(p);
    }
    void calculerTotalPaiements(){
        System.out.println(paiements.size());
    }

    @Override
    public String toString() {
        return "Facture{" +
                "id=" + id +
                ", paiements=" + paiements +
                '}';
    }
}
