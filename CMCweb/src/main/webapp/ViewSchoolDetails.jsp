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

<%
User user = (User) session.getAttribute("loggedInUser");
String schoolName = request.getParameter("schoolName");
String fromSaved = request.getParameter("fromSaved");
University university = null;
List<String> emphases = new ArrayList<>();

if(schoolName != null && !schoolName.isEmpty()) {
    SearchController searchController = new SearchController();
    university = searchController.getUniversityDetails(schoolName);
    
    if(university != null) {
        emphases = searchController.getUniversityEmphases(schoolName);
    }
}

boolean isAlreadySaved = false;
if(user != null && university != null) {
    SearchController searchController = new SearchController();
    isAlreadySaved = searchController.isSchoolSaved(user.getUsername(), schoolName);
}
%>

Hello <%if(user != null){ %>
<%=user.getUsername() %>
<%} %>

<br>
<h2>University Details</h2>
<br>

<% if(university == null) { %>
    <p>Error: University details not found.</p>
<% } else { %>
    <table style="text-align: left; width: 500px;" border="1">
    <tbody>
        <tr>
            <td style="vertical-align: top;">School Name</td>
            <td style="vertical-align: top;"><%= university.getSchool() %></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">State</td>
            <td style="vertical-align: top;"><%= university.getState() %></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Location</td>
            <td style="vertical-align: top;"><%= university.getLocation() %></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Control</td>
            <td style="vertical-align: top;"><%= university.getControl() %></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Number of Students</td>
            <td style="vertical-align: top;"><%= university.getNumberOfStudents() %></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Percent Female</td>
            <td style="vertical-align: top;"><%= university.getPercentFemales() %>%</td>
        </tr>
        <tr>
            <td style="vertical-align: top;">SAT Verbal</td>
            <td style="vertical-align: top;"><%= university.getSATVerbal() %></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">SAT Math</td>
            <td style="vertical-align: top;"><%= university.getSATMath() %></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Expenses</td>
            <td style="vertical-align: top;">$<%= university.getExpenses() %></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Percent Financial Aid</td>
            <td style="vertical-align: top;"><%= university.getPercentFinancialAid() %>%</td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Number of Applicants</td>
            <td style="vertical-align: top;"><%= university.getNumberOfApplicants() %></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Percent Admitted</td>
            <td style="vertical-align: top;"><%= university.getPercentAdmitted() %>%</td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Percent Enrolled</td>
            <td style="vertical-align: top;"><%= university.getPercentEnrolled() %>%</td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Academic Scale (1-5)</td>
            <td style="vertical-align: top;"><%= university.getAcademicsScale() %></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Social Scale (1-5)</td>
            <td style="vertical-align: top;"><%= university.getSocialScale() %></td>
        </tr>
        <tr>
            <td style="vertical-align: top;">Quality of Life Scale (1-5)</td>
            <td style="vertical-align: top;"><%= university.getQualityOfLifeScale() %></td>
        </tr>
        <% if(!emphases.isEmpty()) { %>
            <tr>
                <td style="vertical-align: top;">Emphases</td>
                <td style="vertical-align: top;">
                    <% for(String emphasis : emphases) { %>
                        <%= emphasis %><br>
                    <% } %>
                </td>
            </tr>
        <% } %>
    </tbody>
    </table>

    <br>
    <table style="text-align: left; width: 500px;" border="0">
    <tbody>
        <tr>
            <% if(!isAlreadySaved) { %>
                <td style="vertical-align: top;">
                    <form method="post" action="SaveSchool.jsp">
                        <input type="hidden" name="schoolName" value="<%= university.getSchool() %>">
                        <input type="hidden" name="fromDetails" value="true">
                        <input value="Save School" name="save" type="submit">
                    </form>
                </td>
            <% } %>
            <td style="vertical-align: top;">
                <form method="post" action="ViewSimilarSchools.jsp">
                    <input type="hidden" name="schoolName" value="<%= university.getSchool() %>">
                    <input value="View Similar Schools" name="similar" type="submit">
                </form>
            </td>
            <% if("true".equals(fromSaved)) { %>
                <td style="vertical-align: top;">
                    <form method="post" action="ViewSavedSchools.jsp">
                        <input value="Back to Saved Schools" name="back" type="submit">
                    </form>
                </td>
            <% } else { %>
                <td style="vertical-align: top;">
                    <form method="post" action="SearchResults.jsp">
                        <input value="Back to Search Results" name="back" type="submit">
                    </form>
                </td>
            <% } %>
            <td style="vertical-align: top;">
                <form method="post" action="UserMenu.jsp">
                    <input value="Back to Menu" name="menu" type="submit">
                </form>
            </td>
        </tr>
    </tbody>
    </table>
<% } %>

</body>
</html>