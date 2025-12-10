package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import modele.*;
import dao.*;

public class ChequeServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String path = req.getServletPath();

        if (path.equals("/init")) {
            List<Cheque> liste_cheque = new ArrayList<>();
            //List<Status> listeStatus = new ArrayList<>();
            try {
                liste_cheque = ChequeDAO.findAll();
                //System.err.println("liste_cheque ehh : "+ liste_cheque);
                //listeStatus = StatusDAO.findall();
            } catch (Exception e) {
                e.printStackTrace();
            }

            // DEBUG
            // if (liste_cheque == null) {
            //     System.out.println("DEBUG: liste_cheque est NULL dans le contexte!");
            // } else {
            //     System.out.println("DEBUG: Nombre de chèques: " + liste_cheque.size());
            // }
            // Placer dans la requête pour la JSP
            req.setAttribute("liste_cheque", liste_cheque);
            //req.setAttribute("listeStatus", listeStatus);

            RequestDispatcher dispatcher = req.getRequestDispatcher("/list.jsp");
            dispatcher.forward(req, res);
        } else if (path.equals("/insert")) {

            int idCheque = Integer.parseInt(req.getParameter("idCheque"));
            int idCompte = Integer.parseInt(req.getParameter("idCompte"));
            java.sql.Date date = java.sql.Date.valueOf(req.getParameter("date"));

            Cheque ch = new Cheque();
            ch.setIdCheque(idCheque);
            ch.setIdCompte(idCompte);
            ch.setDateValide(date);

            try {
                ChequeDAO.insert(ch);
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }
}
