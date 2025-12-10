package modele;

import java.util.Date;

public class MvtCompte {

    private int idMvt;
    private Date dateMvt;
    private int idCompte;
    private String type;
    private double montant;
    private String moyen;

    public MvtCompte() {}

    public MvtCompte(int idMvt, Date dateMvt, int idCompte, String type, double montant, String moyen) {
        this.idMvt = idMvt;
        this.dateMvt = dateMvt;
        this.idCompte = idCompte;
        this.type = type;
        this.montant = montant;
        this.moyen = moyen;
    }

    public MvtCompte(int idCompte, String type, double montant, String moyen) {
        this.idCompte = idCompte;
        this.type = type;
        this.montant = montant;
        this.moyen = moyen;
    }

    public int getIdMvt() {
        return idMvt;
    }

    public void setIdMvt(int idMvt) {
        this.idMvt = idMvt;
    }

    public Date getDateMvt() {
        return dateMvt;
    }

    public void setDateMvt(Date dateMvt) {
        this.dateMvt = dateMvt;
    }

    public int getIdCompte() {
        return idCompte;
    }

    public void setIdCompte(int idCompte) {
        this.idCompte = idCompte;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public String getMoyen() {
        return moyen;
    }

    public void setMoyen(String moyen) {
        this.moyen = moyen;
    }
}
