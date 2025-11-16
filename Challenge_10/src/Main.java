//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Projet p = new Projet("build home");

Employe e = new Employe("souhayb");
    Employe e1 = new Employe("souhayb");
    Projet p2 = new Projet("create website");

//p.ajouterEmploye(e);
//p.ajouterEmploye(e1);
e.ajouterProjet(p);
e.ajouterProjet(p2);
System.out.println(e);
}
