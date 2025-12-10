<%@ page import="dao.*" %>
<%@ page import="java.util.*" %>
<%@ page import="modele.*" %>

<% 
int idCheque = Integer.parseInt(request.getParameter("getIdCheque"));
Cheque ch = ChequeDAO.findById(idCheque);
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Update</title>
</head>
<body>
    <form action="edit" method="post">
        <p>
            <label for="idCheque">ID Chèque :</label>
            <input type="number" id="idCheque" name="idCheque" value="<%= ch.getIdCheque() %>" required>
        </p>
        
        <p>
            <label for="idCompte">ID Compte :</label>
            <input type="number" id="idCompte" name="idCompte" value="<%= ch.getIdCompte() %>" required>
        </p>
        
        <p>
            <label for="date">Date de validation :</label>
            <input type="date" id="date" name="date" value="<%= ch.getDateValide() %>" required>
        </p>
        
        <p>
            <input type="submit" value="Edit">
        </p>
    </form>
</body>
</html>