<%@include file="am_I_an_admin.jsp"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="entities.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Profile Form</title>
</head>
<body>
<br>

Hello <%if(user != null){ %>
<%=user.getUsername() %>
<%} %>
<br>
<br>
<br>

<%
if (user != null) {
%>

<table style="text-align: left; width: 266px; height: 228px;" border="1">
	<tbody>
    	<form action="EditUserAction.jsp" method="post">
        <tr>
        	<td style="vertical-align: top;">First Name</td>
            <td style="vertical-align: top;"><input type="text" name="firstname" value="<%=user.getFirstName()%>" required></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Last Name</td>
            <td style="vertical-align: top;"><input type="text" name="lastname" value="<%=user.getLastName()%>" required></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Password</td>
            <td style="vertical-align: top;"><input type="password" name="password" value="<%=user.getPassword()%>" required></td>
        </tr>
        <tr>
            <td></td>
            <td style="vertical-align: top;"><input value="Save Changes" name="Save" type="submit"></td>
        </tr>
        </form>
        <tr>    
            <td></td>
            <form method="post" action="ViewProfile.jsp" name="Cancel">
            <td style="vertical-align: top;"><input value="Cancel" name="Cancel" type="submit"></td>
            </form>
        </tr>
    </tbody>
</table>

<%
} else {
%>
    <p>Please log in to edit your profile.</p>
    <form method="post" action="Login.jsp">
        <input value="Go to Login" name="Login" type="submit">
    </form>
<%
}
%>

</body>
</html> 