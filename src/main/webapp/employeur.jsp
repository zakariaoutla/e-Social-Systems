<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

<div>
    <h1>Gestion des Employeurs</h1>

    <h2>Nouvel employeur</h2>
    <form action="employeur" method="post">
        <label>Entre Raison sociale</label>
        <input type="text" name="raisonSocial" placeholder="Raison sociale">

        <label>Entre Secteur d'activité</label>
        <input type="text" name="secteurActivite" placeholder="Secteur d'activité">

        <button>Add Employeurs</button>
    </form>

    <h2>Liste des employeurs</h2>
    <table border="1">
        <thead>
        <tr>
            <th scope="col">id</th>
            <th scope="col">Raison Social</th>
            <th scope="col">Secteur Activite</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${employeur}" var="emp" >
            <tr>
                <th scope="row">${emp.id}</th>
                <th scope="row">${emp.raisonSocial}</th>
                <th scope="row">${emp.secteurActivite}</th>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
