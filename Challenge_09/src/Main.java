//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Certification c = new Certification("diploma TSDI","12/032/1236");
Etudiant e = new Etudiant("souhayb" , c);
e.attribuerCertification(c);
System.out.println(e);

}
