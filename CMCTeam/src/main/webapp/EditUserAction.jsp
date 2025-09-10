<%@include file="am_I_an_admin.jsp"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="entities.*" %>
<%@page import="cmc.backend.*" %>
<%@page import="cmc.CMCException" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Profile Action</title>
</head>
<body>
<br>

<%
if (user != null) {
    String firstname = request.getParameter("firstname");
    String lastname = request.getParameter("lastname");
    String password = request.getParameter("password");
    
    try {
        
        user.setFirstName(firstname);
        user.setLastName(lastname);
        user.setPassword(password);
        
        
        DatabaseController db = new DatabaseController();
        db.editUser(user);
        
      
        session.setAttribute("loggedInUser", user);
%>
        <table style="text-align: left; width: 266px; height: 228px;" border="1">
            <tbody>
                <tr>
                    <td style="vertical-align: top;">Status</td>
                    <td style="vertical-align: top;">Profile Updated Successfully!</td>
                </tr>
                <tr>
                    <form method="post" action="ViewProfile.jsp">
                    <td style="vertical-align: top;"><input value="View Profile" name="View Profile" type="submit"></td>
                    </form>
                </tr>
            </tbody>
        </table>
<%
    } catch (CMCException e) {
%>
        <table style="text-align: left; width: 266px; height: 228px;" border="1">
            <tbody>
                <tr>
                    <td style="vertical-align: top;">Error</td>
                    <td style="vertical-align: top;"><%=e.getMessage()%></td>
                </tr>
                <tr>
                    <form method="post" action="EditUser.jsp">
                    <td style="vertical-align: top;"><input value="Try Again" name="Try Again" type="submit"></td>
                    </form>
                </tr>
            </tbody>
        </table>
<%
    }
} else {
%>
    <table style="text-align: left; width: 266px; height: 228px;" border="1">
        <tbody>
            <tr>
                <td style="vertical-align: top;">Error</td>
                <td style="vertical-align: top;">Please log in to edit your profile.</td>
            </tr>
            <tr>
                <form method="post" action="Login.jsp">
                <td style="vertical-align: top;"><input value="Go to Login" name="Login" type="submit"></td>
                </form>
            </tr>
        </tbody>
    </table>
<%
}
%>

</body>
</html> 