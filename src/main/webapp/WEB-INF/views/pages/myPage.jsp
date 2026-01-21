<%@ page language="java" %>

<html>
<head>
    <title>Create Profile</title>
</head>
<body>

<h2>Create Profile</h2>

<form action="createProfile" method="post">

    Name: <input type="text" name="name" required /><br><br>
    Email: <input type="email" name="email" required /><br><br>
    Phone: <input type="text" name="phone" required /><br><br>

    <input type="submit" value="Save Profile" />

</form>

<br>
<a href="profileList">View All Profiles</a>

</body>
</html>
