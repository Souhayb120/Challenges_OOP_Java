import java.security.cert.Certificate;

public class Etudiant {
    private int id;
    private String name;
    private Certification certification;
    static int count = 1;

    public Etudiant(String name ,Certification certification ){
        this.id = count++;
        this.name = name;
        this.certification = certification;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Certification getCertification() {
        return certification;
    }

    public void setCertification(Certification certification) {
        this.certification = certification;
    }

    void attribuerCertification(Certification c){
        this.certification = c;
    }

    @Override
    public String toString() {
        return "Etudiant{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", certification=" + certification +
                '}';
    }
}
