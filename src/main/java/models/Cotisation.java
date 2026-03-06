package models;

public class Cotisation {
    private int id;
    private double tauxSalarial;
    private double tauxPatronal;

    public Cotisation() {
    }

    public Cotisation(int id, double tauxSalarial, double tauxPatronal) {
        this.id = id;
        this.tauxSalarial = tauxSalarial;
        this.tauxPatronal = tauxPatronal;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getTauxSalarial() {
        return tauxSalarial;
    }

    public void setTauxSalarial(double tauxSalarial) {
        this.tauxSalarial = tauxSalarial;
    }

    public double getTauxPatronal() {
        return tauxPatronal;
    }

    public void setTauxPatronal(double montantPatronal) {
        this.tauxPatronal = montantPatronal;
    }

    @Override
    public String toString() {
        return "models.Cotisation{" +
                "id=" + id +
                ", tauxSalarial=" + tauxSalarial +
                ", montantPatronal=" + tauxPatronal +
                '}';
    }
}
