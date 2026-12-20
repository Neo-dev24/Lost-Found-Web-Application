<%-- 
    Document   : login
    Created on : 07 Nov 2026, 01:14:52
    Author     : siyan
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Login - Lost and Found</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
  <div class="card auth">
    <h2>Lost &amp; Found - Login</h2>
    <c:if test="${not empty error}"><div class="msg error"><c:out value="${error}"/></div></c:if>
    <c:if test="${not empty success}"><div class="msg success"><c:out value="${success}"/></div></c:if>
    <form action="${pageContext.request.contextPath}/login" method="post">
      <label for="email">Email Address</label>
      <input type="email" id="email" name="email" required>
      <label for="password">Password</label>
      <input type="password" id="password" name="password" required>
      <button class="btn" type="submit">Log In</button>
    </form>
    <p>No account? <a href="${pageContext.request.contextPath}/register.jsp">Register here</a></p>
  </div>
</body>
</html>
