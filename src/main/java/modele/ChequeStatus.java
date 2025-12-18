package modele;

public class ChequeStatus {

    private int id;
    private int idCheque;
    private int idStatus;
    private java.sql.Date dateChange;
    private String porteur;

    public ChequeStatus(int idCheque, int idStatus, String porteur) {
        this.idCheque = idCheque;
        this.idStatus = idStatus;
        this.porteur = porteur;
    }

    public ChequeStatus(int id, int idCheque, int idStatus, java.sql.Date dateChange, String porteur) {
        this.id = id;
        this.idCheque = idCheque;
        this.idStatus = idStatus;
        this.dateChange = dateChange;
        this.porteur = porteur;
    }

    public ChequeStatus() {};

    public int getId() {
        return id;
    }

    public int getIdCheque() {
        return idCheque;
    }

    public int getIdStatus() {
        return idStatus;
    }

    public java.sql.Date getDateChange() {
        return dateChange;
    }

    public String getPorteur() {
        return porteur;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIdCheque(int idCheque) {
        this.idCheque = idCheque;
    }

    public void setIdStatus(int idStatus) {
        this.idStatus = idStatus;
    }

    public void setDateChange(java.sql.Date dateChange) {
        this.dateChange = dateChange;
    }

    public void setPorteur(String porteur) {
        this.porteur = porteur;
    }
}
