public class Voiture {
    private int immatriculation;
    private String marque;
    private int model;


    public Voiture(int immatriculation , String marque , int model){
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.model = model;

    }

    public int getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(int immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        this.model = model;
    }

    void lierCarteGrise(CarteGrise c){
        c.setProprietaire(this);
    }

    @Override
    public String toString() {
        return "Voiture{" +
                "immatriculation=" + immatriculation +
                ", marque='" + marque + '\'' +
                ", model=" + model +
                '}';
    }
}
