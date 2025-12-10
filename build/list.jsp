<%@ page import="dao.*" %>
<%@ page import="java.util.*" %>
<%@ page import="modele.*" %>

<%
List<Cheque> liste_cheque = (List<Cheque>) request.getAttribute("liste_cheque");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cheque</title>
</head>

<body>
    <h3>Liste de cheque : </h3>
    <table border="1px" solid>
        <tr>
            <th>idCheque</th>
            <th>idCompte</th>
            <th>dateValide</th>
        </tr>
        <% 
        for(Cheque cs : liste_cheque){ 
        %>
        <tr>
            <td><%= cs.getIdCheque() %></td>
            <td><%= cs.getIdCompte() %></td>
            <td><%= cs.getDateValide() %></td>
            <td>
                <a href="delete?getIdCheque=<%= cs.getIdCheque() %>">Supprimer</a>
            </td>
            <td>
                <a href="update.jsp?getIdCheque=<%= cs.getIdCheque() %>">Modifier</a>
            </td>
        </tr>
        <% 
        }
        %>
    </table>
    <a href="initStatus">Inserer</a>
</body>
</html>