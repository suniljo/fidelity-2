<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>welcome</title>
</head>
<body>
	<h2>
	 Hi <%=request.getAttribute("name").toString() %>, welcome to Deloitte!!!
	</h2>
	
	<h2>
	 Hi <c:out value="${name }"/>
	</h2>
	
	<h2>
	Hi <c:out value="${requestScope.name}" />
	</h2>
</body>
</html>