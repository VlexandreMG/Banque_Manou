package service;

import modele.EncCheque;
import modele.MvtCompte;
import dao.ChequeStatusDAO;
import dao.MvtCompteDAO;
import dao.database.BaseAccess;
import java.sql.SQLException;
import java.sql.Connection;
import modele.ChequeStatus;
import exception.ChequeIntrouvableException;
import exception.DateIncorrectException;
import exception.SoldeInsuffisantException;
import exception.StatusIncorrectException;

public class ChequeService {
    public static void encaisserCheque(EncCheque ec) throws SQLException , Exception {

        MvtCompte mvc = new MvtCompte(ec.getC().getIdCompte() , "D", ec.getMontant(), "Cheque");
        ChequeStatus cs = new ChequeStatus(ec.getC().getIdCheque(), 3,  ec.getPorteur());
        
        try {
            Connection conn = BaseAccess.connect();
            conn.setAutoCommit(false);

            ChequeIntrouvableException.existe(ec.getC().getIdCheque());
            SoldeInsuffisantException.soldeInsuffisant(ec.getC().getIdCompte() , ec.getMontant());
            StatusIncorrectException.voirStatus(ec.getC().getIdCheque());
            DateIncorrectException.expire(ec.getC().getIdCheque());

            MvtCompteDAO.insert(mvc , conn);
            ChequeStatusDAO.insert(cs , conn);
            
            conn.close();
        } catch (SQLException | ChequeIntrouvableException | SoldeInsuffisantException | StatusIncorrectException | DateIncorrectException e) {
            throw e;
        }
    }
}
