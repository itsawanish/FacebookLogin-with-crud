<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false" %>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Profile List</title>
</head>
<body>

<h2>All Profiles</h2>

<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Phone</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="p" items="${profiles}">
        <tr>
            <td>${p.id}</td>
            <td>${p.name}</td>
            <td>${p.email}</td>
            <td>${p.phone}</td>
            <td>
                <a href="editProfile?id=${p.id}">Edit</a> |
                <a href="deleteProfile?id=${p.id}"
                   onclick="return confirm('Are you sure?')">
                   Delete
                </a>
            </td>
        </tr>
    </c:forEach>

</table>

<br>
<a href="viewProfile">Create New Profile</a>

</body>
</html>
