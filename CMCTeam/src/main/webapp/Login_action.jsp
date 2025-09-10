<%@page language="java" import="cmc.backend.*" import="entities.*"%>
<%AccountController ac = new AccountController();
String username = request.getParameter("Username"); 
String password = request.getParameter("Password");
boolean logout = Boolean.parseBoolean(request.getParameter("logout"));
Account login = ac.login(username, password);%>

<%if(logout){
	session.setAttribute("loggedInUser", null);
	response.sendRedirect("Login.jsp");
	return;
}
else if(login == null){
	session.setAttribute("loggedInUser", null);
	response.sendRedirect("Login.jsp?error=true");
	return;
}
else if(login.isAdmin()){
	session.setAttribute("loggedInUser", login);
	response.sendRedirect("AdminMenu.jsp");
	return;
}
else{
	session.setAttribute("loggedInUser", login);
	response.sendRedirect("UserMenu.jsp");
	return;
}%>