package main;

import dao.ChequeDAO;
import dao.MvtCompteDAO;
import java.sql.SQLException;
import java.time.LocalDate;
import modele.Cheque;
import modele.ChequeStatus;
import modele.EncCheque;
import service.ChequeService;

public class Main {
    public static void main(String[] args) throws SQLException , Exception {
        // ----- SOLDE INSUFFISANT
        Cheque c = ChequeDAO.findById(4);

        double argent = 99.99;

        String humain = "John";

        EncCheque ec = new EncCheque( c , argent , humain);

        ChequeService.encaisserCheque(ec);

        
        //----- MANDEHA ITO

        c = ChequeDAO.findById(4);

        argent = 99.99;

        humain = "Lucas";

        ec = new EncCheque( c , argent , humain);

        ChequeService.encaisserCheque(ec);

        //---- CHEQUE INTROUVABLE
        // atao an'izao satria tsy mety foreign key

        // c = new Cheque(14, 2, java.sql.Date.now());

        // argent = 9999999.99;

        // humain = "Aiky";

        // ec = new EncCheque( c , argent , humain);

        // ChequeService.encaisserCheque(ec);


        //---- STATUS INCORRECT 

        c = ChequeDAO.findById(2);

        argent = 9.99;

        humain = "Marie";

        ec = new EncCheque( c , argent , humain);

        ChequeService.encaisserCheque(ec);

        // -------- DATE INCORRECTE 
        c = ChequeDAO.findById(4);

        argent = 99.99;

        humain = "Paul";

        ec = new EncCheque( c , argent , humain);

        ChequeService.encaisserCheque(ec);

        double sld = MvtCompteDAO.solde(1);

        System.out.println(sld);

        ChequeStatus cs = new ChequeStatus(10,2,1,LocalDate.now(),"Test");        
    }
}
