//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Paiment p = new Paiment(120,"12/45/2012");
Paiment p1 = new Paiment(150,"12/45/2014");
Facture f = new Facture();
Facture f2 = new Facture();
f.ajouterPaiement(p);
f.ajouterPaiement(p1);
f2.ajouterPaiement(p1);
f.calculerTotalPaiements();
System.out.println(f);
System.out.println(f2);
}
