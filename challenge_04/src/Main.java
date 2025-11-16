//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

 Produit p = new Produit("champo" , 120 , 12);
    Produit p1 = new Produit("the" , 120 , 12);
 Command c = new Command();
    Command c1 = new Command();

 c.ajouterProduit(p);
 c.ajouterProduit(p1);

    c1.ajouterProduit(p);
    c1.ajouterProduit(p1);

    System.out.println(c);
    System.out.println(c);
    System.out.println(c1);


}
