//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Auteur a = new Auteur("souhayb hadi");
    Auteur b = new Auteur("Razan hadi");
    Livre l = new Livre("eat that frog");
    Livre l2 = new Livre("eat that aunt");

    a.ajouterLivre(l);
    l.ajouterAuteur(a);

    a.afficheBooks();
    a.ajouterLivre(l2);

    l.ajouterAuteur(b);
    l.afficheAuteurs();


}
