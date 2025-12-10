package modele;

public class Compte {

    private int idCompte;
    private String nomCompte;
    private double solde;
    private int idProprio;

    public Compte(int idCompte, String nomCompte, double solde, int idProprio) {
        this.idCompte = idCompte;
        this.nomCompte = nomCompte;
        this.solde = solde;
        this.idProprio = idProprio;
    }

    public int getIdCompte() {
        return idCompte;
    }

    public String getNomCompte() {
        return nomCompte;
    }

    public double getSolde() {
        return solde;
    }

    public int getIdProprio() {
        return idProprio;
    }

    public void setIdCompte(int idCompte) {
        this.idCompte = idCompte;
    }

    public void setNomCompte(String nomCompte) {
        this.nomCompte = nomCompte;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public void setIdProprio(int idProprio) {
        this.idProprio = idProprio;
    }
}
