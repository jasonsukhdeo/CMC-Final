<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="cmc.backend.*" import="entities.*" import="java.util.*" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>University Details</title>
</head>
<body>

<%User user = (User) session.getAttribute("loggedInUser"); %>

Hello <%if(user != null){ %>
<%=user.getUsername() %>
<%} %>

<br>
<h2>University Details</h2>
<br>

<table style="text-align: left; width: 500px;" border="1">
<tbody>
    <tr>
        <td style="vertical-align: top;">School Name</td>
        <td style="vertical-align: top;">[School Name Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">State</td>
        <td style="vertical-align: top;">[State Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Location</td>
        <td style="vertical-align: top;">[Location Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Control</td>
        <td style="vertical-align: top;">[Control Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Number of Students</td>
        <td style="vertical-align: top;">[Students Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Percent Female</td>
        <td style="vertical-align: top;">[Female % Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">SAT Verbal</td>
        <td style="vertical-align: top;">[SAT Verbal Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">SAT Math</td>
        <td style="vertical-align: top;">[SAT Math Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Expenses</td>
        <td style="vertical-align: top;">[Expenses Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Percent Financial Aid</td>
        <td style="vertical-align: top;">[Financial Aid % Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Number of Applicants</td>
        <td style="vertical-align: top;">[Applicants Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Percent Admitted</td>
        <td style="vertical-align: top;">[Admitted % Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Percent Enrolled</td>
        <td style="vertical-align: top;">[Enrolled % Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Academic Scale (1-5)</td>
        <td style="vertical-align: top;">[Academic Scale Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Social Scale (1-5)</td>
        <td style="vertical-align: top;">[Social Scale Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Quality of Life Scale (1-5)</td>
        <td style="vertical-align: top;">[Quality of Life Scale Placeholder]</td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Emphases</td>
        <td style="vertical-align: top;">[Emphases Placeholder]</td>
    </tr>
</tbody>
</table>

<br>
<table style="text-align: left; width: 500px;" border="0">
<tbody>
    <tr>
        <td style="vertical-align: top;">
            <form method="post" action="SaveSchool.jsp" name="saveSchool">
                <input type="hidden" name="schoolName" value="[School Name Placeholder]">
                <input value="Save School" name="save" type="submit">
            </form>
        </td>
        <td style="vertical-align: top;">
            <form method="post" action="SearchResults.jsp" name="backToSearch">
                <input value="Back to Search Results" name="back" type="submit">
            </form>
        </td>
        <td style="vertical-align: top;">
            <form method="post" action="UserMenu.jsp" name="backToMenu">
                <input value="Back to Menu" name="menu" type="submit">
            </form>
        </td>
    </tr>
</tbody>
</table>

</body>
</html>