<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="cmc.backend.*" import="entities.*" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Universities</title>
</head>
<body>

<%User user = (User) session.getAttribute("loggedInUser"); %>

Hello <%if(user != null){ %>
<%=user.getUsername() %>
<%} %>

<br>
<h2>Search for Universities</h2>
<br>

<form method="post" action="SearchResults.jsp" name="searchForm">
<table style="text-align: left; width: 500px;" border="1">
<tbody>
    <tr>
        <td style="vertical-align: top;">State</td>
        <td style="vertical-align: top;"><input name="state" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Location</td>
        <td style="vertical-align: top;"><input name="location" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Control</td>
        <td style="vertical-align: top;"><input name="control" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Number of Students</td>
        <td style="vertical-align: top;"><input name="studentNum" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Percent Female</td>
        <td style="vertical-align: top;"><input name="femalePercent" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">SAT Verbal</td>
        <td style="vertical-align: top;"><input name="satVerbal" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">SAT Math</td>
        <td style="vertical-align: top;"><input name="satMath" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Expenses</td>
        <td style="vertical-align: top;"><input name="expenses" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Percent Financial Aid</td>
        <td style="vertical-align: top;"><input name="financialAid" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Number of Applicants</td>
        <td style="vertical-align: top;"><input name="applicants" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Percent Admitted</td>
        <td style="vertical-align: top;"><input name="admitted" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Percent Enrolled</td>
        <td style="vertical-align: top;"><input name="enrolled" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Academic Scale (1-5)</td>
        <td style="vertical-align: top;"><input name="academicsScale" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Social Scale (1-5)</td>
        <td style="vertical-align: top;"><input name="socialScale" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">Quality of Life Scale (1-5)</td>
        <td style="vertical-align: top;"><input name="qualityOfLifeScale" type="text"></td>
    </tr>
    <tr>
        <td style="vertical-align: top;">
            <input value="Search" name="search" type="submit">
        </td>
        <td style="vertical-align: top;">
            <input value="Cancel" name="cancel" type="button" onclick="window.location='UserMenu.jsp'">
        </td>
    </tr>
</tbody>
</table>
</form>

</body>
</html>