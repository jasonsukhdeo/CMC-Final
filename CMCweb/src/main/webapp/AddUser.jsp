<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add User</title>
    <style>
        body {
            text-align: center;
            font-family: Arial, sans-serif;
        }
        table {
            margin: auto;
            margin-top: 50px;
            border-collapse: collapse;
            width: 80%;
        }
        
        
    </style>
</head>
<body>

<h1>Add user</h1>

<form action="AddUserAction.jsp" method="post">
    <table>
        <tr>
            <th>Username</th>
            <th>Password</th>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Regular User<br>(click to change type)</th>
        </tr>
        <tr>
            <td><input type="text" name="username" required></td>
            <td><input type="password" name="password" required></td>
            <td><input type="text" name="firstname" required></td>
            <td><input type="text" name="lastname" required></td>
            <td>
                <select name="userType">
                    <option value="regular">Regular User</option>
                    <option value="admin">Admin</option>
                </select>
            </td>
        </tr>
    </table>

    <div class="button-container">
        <button type="submit">Complete</button>
    </div>
</form>

</body>
</html>
