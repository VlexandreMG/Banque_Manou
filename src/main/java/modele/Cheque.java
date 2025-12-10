package modele;

public class Cheque {

    private int idCheque;
    private int idCompte;
    private java.sql.Date dateValide;

    public Cheque(int idCheque, int idCompte, java.sql.Date dateValide) {
        this.idCheque = idCheque;
        this.idCompte = idCompte;
        this.dateValide = dateValide;
    }

    public Cheque() {};

    public int getIdCheque() {
        return idCheque;
    }

    public int getIdCompte() {
        return idCompte;
    }

    public java.sql.Date getDateValide() {
        return dateValide;
    }

    public void setIdCheque(int idCheque) {
        this.idCheque = idCheque;
    }

    public void setIdCompte(int idCompte) {
        this.idCompte = idCompte;
    }

    public void setDateValide(java.sql.Date dateValide) {
        this.dateValide = dateValide;
    }
}
