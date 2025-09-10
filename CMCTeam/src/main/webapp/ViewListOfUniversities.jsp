<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View List of University</title>
 <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }
        table {
            border-collapse: collapse;
            margin: 20px 0;
        }
        table, th, td {
            border: 1px solid black;
        }
        th, td {
            padding: 8px;
            text-align: center;
        }
        .back-link {
            margin-top: 20px;
        }
    </style>
</head>
<body style="text-align: left;">

<div style="display: flex; flex-direction: column; align-items: flex-start;">
    <a href="Login_action.jsp?logout=true">Logout</a>
    <a href="AdminMenu.jsp">Back to Main Menu</a>
    <a href="NoneYet.jsp">Add New University</a>
</div>

<%
String[] users = (String[]) request.getParameterValues("University");
%>
<div>
	<table>
	<%for(int r = 0; r<=4;r++){%>
		<tr> <%for(int c = 0;c<=4;c++){ %>
			<td> Info </td>
			<%}%>
		</tr>		
	<%}%>
	
	</table>

</div>
</body>
</html>
