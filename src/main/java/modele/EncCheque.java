package modele;

public class EncCheque {
    Cheque c;
    double montant;
    String porteur;
    
    public EncCheque(Cheque c, double montant, String porteur) {
        this.c = c;
        this.montant = montant;
        this.porteur = porteur;
    }

    public void setC(Cheque c) {
        this.c = c;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public void setPorteur(String porteur) {
        this.porteur = porteur;
    }

    public Cheque getC() {
        return c;
    }

    public double getMontant() {
        return montant;
    }
    
    public String getPorteur() {
        return porteur;
    }
    
}
