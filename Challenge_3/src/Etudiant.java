import java.util.ArrayList;
import java.util.List;

public class Etudiant {
    private int id;
    private String name;
    List<Cours> coursSuivis;
static int count = 0;
    public Etudiant(String name){
        this.id = count++;
        this.name = name;
        coursSuivis = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

   public void inscrire(Cours c){
        coursSuivis.add(c);
   }

    public List<Cours> getCoursSuivis() {
        return coursSuivis;
    }

    public void setCoursSuivis(List<Cours> coursSuivis) {
        this.coursSuivis = coursSuivis;
    }


}
