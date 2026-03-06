package models;

public class Assure {
    private int id;
    private String nom;
    private double salaireMensuel;

    public Assure() {
    }

    public Assure(int id, String nom, double salaireMensuel) {
        this.id = id;
        this.nom = nom;
        this.salaireMensuel = salaireMensuel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getSalaireMensuel() {
        return salaireMensuel;
    }

    public void setSalaireMensuel(double salaireMensuel) {
        this.salaireMensuel = salaireMensuel;
    }

    @Override
    public String toString() {
        return "models.Assure{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", salaireMensuel=" + salaireMensuel +
                '}';
    }
}
