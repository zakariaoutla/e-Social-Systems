package models;

public class Employeur {
    private int id;
    private String raisonSocial;
    private String secteurActivite;

    public Employeur() {
    }

    public Employeur(int id, String raisonSocial, String secteurActivite) {
        this.id = id;
        this.raisonSocial = raisonSocial;
        this.secteurActivite = secteurActivite;
    }

    public Employeur(String raisonSocial, String secteurActivite) {
        this.raisonSocial = raisonSocial;
        this.secteurActivite = secteurActivite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRaisonSocial() {
        return raisonSocial;
    }

    public void setRaisonSocial(String raisonSocial) {
        this.raisonSocial = raisonSocial;
    }

    public String getSecteurActivite() {
        return secteurActivite;
    }

    public void setSecteurActivite(String secteurActivite) {
        this.secteurActivite = secteurActivite;
    }

    @Override
    public String toString() {
        return "models.Employeur{" +
                "id=" + id +
                ", raisonSocial='" + raisonSocial + '\'' +
                ", secteurActivite='" + secteurActivite + '\'' +
                '}';
    }
}
