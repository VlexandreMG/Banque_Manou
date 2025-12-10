package exception;

import java.sql.SQLException;
import dao.MvtCompteDAO;

public class SoldeInsuffisantException extends RuntimeException {
    public SoldeInsuffisantException(String message) {
        super(message);
    }

    public static void soldeInsuffisant(int idCompte , double montant) throws SoldeInsuffisantException , SQLException {
        if ( MvtCompteDAO.solde(idCompte) < montant ) {
            throw new SoldeInsuffisantException("Le compte avec l'id " + idCompte + " n'a que " + MvtCompteDAO.solde(idCompte) + " pour le retrait de  " + montant); 
        }
    }
}
