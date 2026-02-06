<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Réservations</title>
</head>
<body>
<h1>Liste des réservations</h1>

<form method="get" action="/reservations">
    <label>Filtrer par date</label>
    <input type="date" name="date" value="${date}" />
    <button type="submit">Filtrer</button>
    <a href="/reservations">Réinitialiser</a>
</form>

<table border="1" cellpadding="6" cellspacing="0">
    <thead>
    <tr>
        <th>ID</th>
        <th>id_client</th>
        <th>nb_passager</th>
        <th>date_heure_arrive</th>
        <th>id_hotel</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${reservations}" var="r">
        <tr>
            <td>${r.id}</td>
            <td>${r.idClient}</td>
            <td>${r.nbPassager}</td>
            <td>${r.dateHeureArrive}</td>
            <td>${r.idHotel}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
