<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="cmc.backend.*" import="entities.*" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Main Menu</title>
</head>
<body>

<a href="Login_action.jsp?logout=true">Logout</a>
<br><br>

<%User user = (User) session.getAttribute("loggedInUser"); %>

Hello <%if(user != null){ %>
<%=user.getUsername() %>
<%} %>
<br><br>

<table style="text-align: left; width: 100%;" border="1" cellpadding="2"
cellspacing="2">
<tbody>

<tr align="center">
	<td style="vertical-align: top;">View Profile
	</td>
	<td style="vertical-align: top; text-align: center;">View Saved Schools
	</td>
	<td style="vertical-align: top; text-align: center;">Search
	</td>	
</tr>
<tr>
	<td style="vertical-align: top; text-align: center;">
		<form method="post" action="ViewProfile.jsp" name="viewp">
    	<input name="View" value="View" type="submit">
		</form>
	</td>
	<td style="vertical-align: top; text-align: center;">
		<form method="post" action="ViewSavedSchools.jsp" name="views">
    	<input name="View" value="View" type="submit">
		</form>
	</td>
	<td style="vertical-align: top; text-align: center;">
		<form method="post" action="Search.jsp" name="search">
    	<input name="Search" value="Search" type="submit">
		</form>
	</td>	
</tr>
</tbody>
</table>
</body>
</html>