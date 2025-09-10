<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="cmc.backend.*" import="entities.*" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Menu</title>
</head>
<body>
<%Admin admin = (Admin) session.getAttribute("loggedInUser"); %>

<a href="Login_action.jsp?logout=true">Logout</a>
<br><br>

Hello <%if(admin != null){ %>
<%=admin.getUsername() %>
<%} %>
<br><br>

<table style="text-align: left; width: 100%;" border="1" cellpadding="2"
cellspacing="2">
<tbody>

<tr align="center">
	<td style="vertical-align: top;">View Profile
	</td>
	<td style="vertical-align: top; text-align: center;">View User List
	</td>
	<td style="vertical-align: top; text-align: center;">University Management
	</td>	
</tr>
<tr>
	<td style="vertical-align: top; text-align: center;">
		<form method="post" action="ViewProfile.jsp" name="viewp">
    	<input name="View" value="View" type="submit">
		</form>
	</td>
	<td style="vertical-align: top; text-align: center;">
		<form method="post" action="ViewListOfUsers.jsp" name="viewul">
    	<input name="View" value="View" type="submit">
		</form>
	</td>
	<td style="vertical-align: top; text-align: center;">
		<form method="post" action="ViewListOfUniversities.jsp" name="search">
    	<input name="Search" value="Search" type="submit">
		</form>
	</td>	
</tr>
</tbody>
</table>
</body>
</html>