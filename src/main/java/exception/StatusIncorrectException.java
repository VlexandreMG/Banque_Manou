package exception;

import java.sql.SQLException;

import dao.ChequeStatusDAO;
import modele.ChequeStatus;

public class StatusIncorrectException extends RuntimeException {
    public StatusIncorrectException(String message) {
        super(message);
    }

    public static void voirStatus(int idCheque) throws StatusIncorrectException , SQLException {
        ChequeStatus cs = ChequeStatusDAO.actualStatus(idCheque);

        if ( cs.getIdStatus() == 1 ) {
            throw new StatusIncorrectException("Le cheque avec l'id " + idCheque + " a deja ete encaisse."); 
        } else if ( cs.getIdStatus() == 2 ) {
            throw new StatusIncorrectException("Le cheque avec l'id " + idCheque + " has been stolen."); 
        }
    }
}
