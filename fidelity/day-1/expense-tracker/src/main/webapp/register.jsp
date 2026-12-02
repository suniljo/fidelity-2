<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="styles.css" />
<title>Expense Tracker | User Registration</title>
</head>
<body>
	<main class="panel">
		<h1>Create Account</h1>
		
		<%
		 if(request.getAttribute("error") != null){
		%>
			<p class="error">
			  <%=request.getAttribute("error").toString() %>
			</p>
		<%
		 }
		%>
		<form action="register" method="post">
			<label for="fn">Full Name</label> 
			<input type="text" name="fullName" required maxlength="100" autofocus="autofocus" id="fn" /> 
			
			<label for="email">Email</label>
			<input type="email" name="email" required maxlength="150" id="email" />

			<label for="pass">Password (minimum 8 characters)</label> <input
				type="password" name="password" minlength="8" required id="pass" />

			<button>Create Account</button>

			<p>
				Already registered? <a href="login.jsp">Login</a>
		</form>

	</main>
</body>
</html>