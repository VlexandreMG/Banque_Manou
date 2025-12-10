package exception;

import dao.ChequeDAO;
import java.sql.SQLException;

public class ChequeIntrouvableException extends RuntimeException {
    public ChequeIntrouvableException(String message) {
        super(message);
    }

    public static void existe(int idCheque) throws ChequeIntrouvableException , SQLException {
        if ( ChequeDAO.findById(idCheque) == null ) {
            throw new ChequeIntrouvableException("Le cheque avec l'id " + idCheque + " est introuvable."); 
        }
    }
}
