<%--
<%
 response.sendRedirect("login.jsp");
%>
--%>

<%
//Redirects to login.jsp after 5 seconds
response.setHeader("Refresh", "5; URL=login.jsp");
%>
<style>
 body{
  margin:0px;
  text-align: center;
  background:linear-gradient(to right, black, white, black);
  color: blue;
 }
</style>
<body>
<h1>Expense Tracker</h1>
<img src="images/loader.gif"/>
</body>