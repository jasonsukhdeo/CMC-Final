<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="cmc.backend.*" import="entities.*" import="java.util.*" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Saved Schools</title>
</head>
<body>

<%User user = (User) session.getAttribute("loggedInUser"); %>

Hello <%if(user != null){ %>
<%=user.getUsername() %>
<%} %>

<br>
<h2>Your Saved Schools</h2>
<br>

<table style="text-align: left; width: 600px;" border="1">
<tbody>
    <tr>
        <td style="vertical-align: top; font-weight: bold;">School Name</td>
        <td style="vertical-align: top; font-weight: bold;">State</td>
        <td style="vertical-align: top; font-weight: bold;">Location</td>
        <td style="vertical-align: top; font-weight: bold;">Control</td>
        <td style="vertical-align: top; font-weight: bold;">Actions</td>
    </tr>
    <tr>
        <td colspan="5" style="vertical-align: top; text-align: center;">
            No saved schools to display
        </td>
    </tr>
</tbody>
</table>

<br>
<form method="post" action="UserMenu.jsp" name="goBack">
    <input value="Back to Menu" name="goBack" type="submit">
</form>

</body>
</html>