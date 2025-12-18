<%@ page import="dao.*" %>
<%@ page import="java.util.*" %>
<%@ page import="modele.*" %>

<% 
int idCheque = Integer.parseInt(request.getParameter("getIdCheque"));
Cheque ch = ChequeDAO.findById(idCheque);

List<ChequeStatus> listeChequeStatus = new ArrayList<>();
listeChequeStatus = ChequeStatusDAO.findByIdCheque(idCheque);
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

    <table border="1">
        <tr>
            <th>IdCheque</th>
            <th>IdStatus</th>
            <th>DateChange</th>
            <th>Porteur</th>
        </tr>

    <% 
        for(ChequeStatus cs : listeChequeStatus) { %>
            <tr>
                <form action="" method="get">
                    <td>
                        <input type="text" name="idCheque" id="idCheque" value="<%= cs.getIdCheque() %>">
                    </td>
                    <td>
                        <input type="text" name="idStatus" id="idStatus" value="<%= cs.getIdStatus() %>">
                    </td>
                    <td>
                        <input type="date" name="idDate" id="idDate" value="<%= cs.getDateChange() %>">
                    </td>
                    <td>
                        <input type="text" name="idPorteur" id="idPorteur" value="<%= cs.getPorteur() %>">
                    </td>
                    <td>
                        <a href="edit">Modifier</a>
                    </td>
                    <td>
                        <a href="deleteStatus?idCheque=<%= cs.getIdCheque() %>">Supprimer</a>
                    </td>
                </form> 
           </tr>
        <% }
    %>
    </table>
</body>
</html>