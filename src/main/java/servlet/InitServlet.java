package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import modele.*;
import dao.*;

public class InitServlet extends HttpServlet {

    public void init() throws ServletException {
        
    }
    
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {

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
    }
}