<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         isELIgnored="false" %>


<html>
<head>
    <title>Edit Profile</title>
</head>
<body>

<h2>Edit Profile</h2>

<form action="updateProfile" method="post">

    <!-- VERY IMPORTANT -->
    <input type="hidden" name="id" value="${profile.id}" />

    Name:
    <input type="text" name="name" value="${profile.name}" /><br><br>

    Email:
    <input type="text" name="email" value="${profile.email}" /><br><br>

    Phone:
    <input type="text" name="phone" value="${profile.phone}" /><br><br>

    <input type="submit" value="Update Profile" />

</form>

<br>
<a href="profileList">Back to List</a>

</body>
</html>
