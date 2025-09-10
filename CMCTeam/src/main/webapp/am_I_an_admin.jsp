<%Account user = (Account) session.getAttribute("loggedInUser");
if(user.isAdmin()){
	user = (Admin) session.getAttribute("loggedInUser"); 
}
else{
	user = (User) session.getAttribute("loggedInUser"); 
}
%>