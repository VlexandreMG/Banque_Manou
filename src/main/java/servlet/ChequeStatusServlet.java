package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import modele.*;
import dao.*;

public class ChequeStatusServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String path = req.getServletPath();

        if (path.equals("/deleteStatus")) {
            
            int idcheque = Integer.parseInt(req.getParameter("idCheque"));
            try {
                ChequeStatusDAO.deleteByIdCheque(idcheque);
                res.getWriter().write("Effacer ilay chequeStatus");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
