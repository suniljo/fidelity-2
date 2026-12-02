<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="styles.css" />
<title>Expense Tracker || Login</title>
</head>
<body>
	<main class="panel">
		<h1>Expense Manager</h1>
		<p>Sign into manager your expenses</p>
		
		<%
		if (request.getParameter("registered") != null) {
		%><p class="success">Account created. Please log in.</p>
		<%
		}
		%>
		
		<%
		if (request.getAttribute("error") != null) {%>
		<p class="error"> <%=request.getAttribute("error").toString() %> </p>
		<%
		}
		%>		

		<form action="login" method="post">
			<label>Email</label> 
			<input type="email" name="email" required autofocus="autofocus"> 
			
			<label>Password</label> 
			<input type="password" name="password" required>

			<button>Login</button>
		</form>
		<p>
			New user? <a href="register.jsp">Create an account</a>
		</p>

	</main>
</body>
</html>