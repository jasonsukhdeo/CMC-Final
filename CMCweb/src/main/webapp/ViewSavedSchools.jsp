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

<%
User user = (User) session.getAttribute("loggedInUser");
List<University> savedSchools = new ArrayList<>();

if(user != null) {
    SearchController searchController = new SearchController();
    savedSchools = searchController.getSavedSchoolsWithInfo(user.getUsername());
}
%>

Hello <%if(user != null){ %>
<%=user.getUsername() %>
<%} %>

<br>
<h2>Your Saved Schools</h2>
<br>

<table style="text-align: left; width: 700px;" border="1">
<tbody>
    <tr>
        <td style="vertical-align: top; font-weight: bold;">School Name</td>
        <td style="vertical-align: top; font-weight: bold;">State</td>
        <td style="vertical-align: top; font-weight: bold;">Location</td>
        <td style="vertical-align: top; font-weight: bold;">Control</td>
        <td style="vertical-align: top; font-weight: bold;">Date Saved</td>
        <td style="vertical-align: top; font-weight: bold;">Actions</td>
    </tr>
    <% if(savedSchools.isEmpty()) { %>
        <tr>
            <td colspan="6" style="vertical-align: top; text-align: center;">
                No saved schools to display
            </td>
        </tr>
    <% } else { %>
        <% for(University school : savedSchools) { %>
            <tr>
                <td style="vertical-align: top;"><%= school.getSchool() %></td>
                <td style="vertical-align: top;"><%= school.getState() %></td>
                <td style="vertical-align: top;"><%= school.getLocation() %></td>
                <td style="vertical-align: top;"><%= school.getControl() %></td>
                <td style="vertical-align: top;"><%= school.getTimestamp() %></td>
                <td style="vertical-align: top;">
                    <form method="post" action="ViewSchoolDetails.jsp">
                        <input type="hidden" name="schoolName" value="<%= school.getSchool() %>">
                        <input type="hidden" name="fromSaved" value="true">
                        <input type="submit" value="View">
                    </form>
                    <form method="post" action="RemoveSavedSchool.jsp">
                        <input type="hidden" name="schoolName" value="<%= school.getSchool() %>">
                        <input type="submit" value="Remove">
                    </form>
                </td>
            </tr>
        <% } %>
    <% } %>
</tbody>
</table>

<br>
<form method="post" action="UserMenu.jsp" name="goBack">
    <input value="Back to Menu" name="goBack" type="submit">
</form>

</body>
</html>