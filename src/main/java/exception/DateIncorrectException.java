package exception;

import dao.*;
import java.sql.*;
import modele.*;

public class DateIncorrectException extends RuntimeException {
    public DateIncorrectException(String message) {
        super(message);
    }

    public static void expire(int idCheque) throws DateIncorrectException, SQLException {
        Cheque c = ChequeDAO.findById(idCheque);
        
        // Création d'une java.sql.Date pour aujourd'hui
        Date aujourdhui = new Date(System.currentTimeMillis());
        
        // Comparaison directe avec java.sql.Date (compare les timestamps)
        if (c.getDateValide().before(aujourdhui)) {
            throw new DateIncorrectException("Le cheque avec l'id " + idCheque + " est expire. Date validite finale : " + c.getDateValide().toString()); 
        }
    }       
}