//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Instructor instructor = new Instructor("souhayb hadi" , "math");
        Instructor instructor2 = new Instructor("souhayb hadi" , "math");
        Cours c = new Cours("math et algebra" , "just a methode");
        Cours c1 = new Cours("islamic" , "just a islamic");
        Cours c2 = new Cours("phisic" , "rectangle");
        instructor.ajouterCours(c);
        instructor.ajouterCours(c1);
        instructor.ajouterCours(c2);
        instructor2.ajouterCours(c);
        System.out.println(instructor);
        System.out.println(instructor2);
    }
}