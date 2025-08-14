<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
    <title>View Cities</title>
    <link href="/css/common.css" rel="stylesheet">
</head>
<body>
<table>
    <thead>
    <tr>
        <th>Name</th>
        <th>Origin</th>
        <th>Population</th>
        <th>Region</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${cities}" var="city">
        <tr>
            <td>${city.name}</td>
            <td>${city.origin}</td>
            <td>${city.population}</td>
            <td>${city.region}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>