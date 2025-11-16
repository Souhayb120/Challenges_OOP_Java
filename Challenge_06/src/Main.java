//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Bibliotheque b = new Bibliotheque("souhayb's bibleo ");
    Livres l = new Livres("eat that frog" , "james" , 13542654);
    Livres l2 = new Livres("another book" , "james konan" , 13542654);

    b.ajouterLivre(l);
    b.ajouterLivre(l2);
    b.afficherLivres();
    b.deleteBook(l2);
    b.afficherLivres();

}
