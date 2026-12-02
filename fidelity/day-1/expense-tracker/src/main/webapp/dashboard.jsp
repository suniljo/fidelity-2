<%@ page contentType="text/html;charset=UTF-8" isELIgnored="false"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<title>Expense Tracker || Dashboard</title>
<link rel="stylesheet" href="styles.css">
</head>
<body>
	<nav>
		<b>Expense Manager</b>Expenses
		<form action="logout" method="post">
			<button class="small">Logout</button>
		</form>
	</nav>
	<main class="content">
		<h1>
			Welcome,
			<c:out value="${sessionScope.displayName}" />!
		</h1>

	</main>
</body>
</html>
