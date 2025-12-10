package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import modele.*;
import dao.*;

public class DeleteServlet extends HttpServlet {

     protected void doGet(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {
            
            int id = Integer.parseInt(req.getParameter("getId"));
            try {
            ChequeStatusDAO.delete(id);
            res.sendRedirect("init");    
            } catch (Exception e) {
                e.printStackTrace();
            }
    }
}