//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
Etudiant e = new Etudiant("souhayb");
Etudiant e1 = new Etudiant("ayoub");
Cours c = new Cours("math");
c.ajouterEtudiant(e);
e.inscrire(c);
System.out.println(e.getName());
System.out.println(c.getTitre());
    }
}