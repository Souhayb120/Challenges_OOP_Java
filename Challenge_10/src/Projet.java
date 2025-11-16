import java.util.ArrayList;
import java.util.List;

public class Projet {
    private String nom;
    private List<Employe> equip;

    public Projet(String nom){
        this.nom = nom;
        this.equip = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Employe> getEquip() {
        return equip;
    }

    public void setEquip(List<Employe> equip) {
        this.equip = equip;
    }

    void ajouterEmploye(Employe e){
        this.equip.add(e);
        System.out.println(e + " added successfuly to the equip " + this.nom);



    }

    @Override
    public String toString() {
        return "Projet{" +
                "nom='" + nom + '\'';
    }
}
