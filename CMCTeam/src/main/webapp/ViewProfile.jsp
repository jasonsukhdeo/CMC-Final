<%@include file="am_I_an_admin.jsp"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="entities.*" %>
<!DOCTYPE html>
<html>
<head>

<title>View Profile Form</title>
</head>
<body>
<br>

Hello <%if(user != null){ %>
<%=user.getUsername() %>
<%} %>
<br><br><br>

<table style="text-align: left; width: 266px; height: 228px;"
border="1" >
<tbody>
	<tr>
		<td style="vertical-align: top;">First Name</td>
		<td style="vertical-align: top;"><%=user.getFirstName() %></td>
	</tr>
	<tr>
		<td style="vertical-align: top;">Last Name</td>
		<td style="vertical-align: top;"><%=user.getLastName() %></td>
	</tr>
	<tr>
		<td style="vertical-align: top;">Username</td>
		<td style="vertical-align: top;"><%=user.getUsername() %> </td>
	</tr>
	<tr>
		<td style="vertical-align: top;">Password</td>
		<td style="vertical-align: top;"><%=user.getPassword() %></td>
	</tr>
	<tr>
		<td style="vertical-align: top;">Type</td>
		<td style="vertical-align: top;"><%if(user.isAdmin()){ %>a<%}else{ %>u<%} %> </td>
	</tr>
	<tr>
		<td style="vertical-align: top;">Status</td>
		<td style="vertical-align: top;"><%=user.getActivated() %></td>
	</tr>

	<tr>
		<%if(user.isAdmin()){ %>
			<form method="post" action="AdminMenu.jsp" name="GoBack">
			<td style="vertical-align: top;"><input value="Go Back" name="Go Back" type="submit"></td>
			</form>
		<%}else{ %>
			<form method="post" action="UserMenu.jsp" name="GoBack">
			<td style="vertical-align: top;"><input value="Go Back" name="Go Back" type="submit"></td>
			</form>
		<%} %>
		<form method="post" action="EditUser.jsp" name="Edit">
		<td style="vertical-align: top;"><input value="Edit" name="Edit" type="submit"></td>
		</form>
	</tr>
</tbody>
</table>

</body>
</html>
