<%@ page import="java.util.*" %>
<%@ page import="modele.*" %>

<%
List<Status> listeStatus = (List<Status>) request.getAttribute("listeStatus");

// Gestion du cas où listeStatus serait null
if (listeStatus == null) {
    listeStatus = new ArrayList<>();
}
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Insertion de Chèque</title>
</head>
<body>
    <h3>Insertion de Chèque</h3>
    
    <form action="insert" method="post">
        <p>
            <label for="idCheque">ID Chèque :</label>
            <input type="number" id="idCheque" name="idCheque" required>
        </p>
        
        <p>
            <label for="idCompte">ID Compte :</label>
            <input type="number" id="idCompte" name="idCompte" required>
        </p>
        
        <p>
            <label for="date">Date de validation :</label>
            <input type="date" id="date" name="date" required>
        </p>
        
        <p>
            <label for="status">Statut :</label>
            <select id="status" name="idStatus" required>
                <option value="">-- Sélectionner un statut --</option>
                <% 
                for (Status status : listeStatus) { 
                %>
                <option value="<%= status.getId() %>">
                    <%= status.getLibelle() %>
                </option>
                <% 
                } 
                %>
            </select>
        </p>
        
        <p>
            <input type="submit" value="Insérer">
        </p>
        
        <%-- Message d'erreur si liste vide --%>
        <% if (listeStatus.isEmpty()) { %>
        <p class="error">Attention : Aucun statut disponible dans la base de données.</p>
        <% } %>
    </form>

    
    
    <p><a href="init">Retour à la liste des chèques</a></p>
</body>
</html>