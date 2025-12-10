package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import modele.*;
import dao.*;

public class AddChequeStatus extends HttpServlet {
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {

            int idCheque = Integer.parseInt(req.getParameter("idCheque"));
            int idStatus = Integer.parseInt(req.getParameter("idStatus"));

            ChequeStatus cs = new ChequeStatus();
            cs.setIdCheque(idCheque);
            cs.setIdStatus(idStatus);            

            try {
                ChequeStatusDAO.insert(cs);
                RequestDispatcher dispatch = req.getRequestDispatcher("/list.jsp");
                dispatch.forward(req,res);
            } catch (Exception e) {
                e.printStackTrace();
            }
    }
}