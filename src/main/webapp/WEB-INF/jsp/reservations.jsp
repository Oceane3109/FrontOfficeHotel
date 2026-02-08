<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Réservations</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
<h1>🏨 Liste des réservations</h1>

<div class="container">
    <form method="get" action="/reservations">
        <label>Filtrer par date</label>
        <input type="date" name="date" value="${date}" />
        <button type="submit">Filtrer</button>
        <a href="/reservations">Réinitialiser</a>
    </form>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Client</th>
            <th>Passagers</th>
            <th>Date d'arrivée</th>
            <th>Hôtel</th>
        </tr>
        </thead>
        <tbody>
        <c:choose>
            <c:when test="${empty reservations}">
                <tr>
                    <td colspan="5" class="empty-message">Aucune réservation trouvée</td>
                </tr>
            </c:when>
            <c:otherwise>
                <c:forEach items="${reservations}" var="r">
                    <tr>
                        <td><strong>#${r.id}</strong></td>
                        <td>${r.idClient}</td>
                        <td>${r.nbPassager}</td>
                        <td>${r.dateHeureArrive}</td>
                        <td>${r.idHotel}</td>
                    </tr>
                </c:forEach>
            </c:otherwise>
        </c:choose>
        </tbody>
    </table>
</div>
</body>
</html>
