package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import modele.*;
import dao.*;

public class UpdateServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {

            int idCheque = Integer.parseInt(req.getParameter("idCheque"));
            int idCompte = Integer.parseInt(req.getParameter("idCompte"));
            java.sql.Date date = java.sql.Date.valueOf(req.getParameter("date"));

            Cheque ch = new Cheque();
            ch.setIdCheque(idCheque);
            ch.setIdCompte(idCompte);            
            ch.setDateValide(date);

            try {
                ChequeDAO.update(ch);           

                RequestDispatcher dispatch = req .getRequestDispatcher("/list.jsp");
                dispatch.forward(req,res);
            } catch (Exception e) {
                e.printStackTrace();
            }
    }
}