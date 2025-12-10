package modele;

import java.time.LocalDate;

public class ChequeStatus {

    private int id;
    private int idCheque;
    private int idStatus;
    private LocalDate dateChange;
    private String porteur;

    public ChequeStatus(int idCheque, int idStatus, String porteur) {
        this.idCheque = idCheque;
        this.idStatus = idStatus;
        this.porteur = porteur;
    }

    public ChequeStatus(int id, int idCheque, int idStatus, LocalDate dateChange, String porteur) {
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

    public LocalDate getDateChange() {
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

    public void setDateChange(LocalDate dateChange) {
        this.dateChange = dateChange;
    }

    public void setPorteur(String porteur) {
        this.porteur = porteur;
    }
}
