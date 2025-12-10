package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import modele.*;
import dao.*;

public class InsertServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {
            List<Status> listeStatus = new ArrayList<>();

            int idCheque = Integer.parseInt(req.getParameter("idCheque"));
            int idCompte = Integer.parseInt(req.getParameter("idCompte"));
            java.sql.Date date = java.sql.Date.valueOf(req.getParameter("date"));

            Cheque ch = new Cheque();
            ch.setIdCheque(idCheque);
            ch.setIdCompte(idCompte);            
            ch.setDateValide(date);

            try {
                ChequeDAO.insert(ch);           
                listeStatus = StatusDAO.findall();
                req.setAttribute("listeStatus",listeStatus);

                RequestDispatcher dispatch = req.getRequestDispatcher("/list.jsp");
                dispatch.forward(req,res);
            } catch (Exception e) {
                e.printStackTrace();
            }
    }
}