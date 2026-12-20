<%-- 
    Document   : register
    Created on : 07 Nov 2026, 01:19:16
    Author     : siyan
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Register - Lost and Found</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
  <div class="card auth">
    <h2>Create an Account</h2>
    <c:if test="${not empty error}"><div class="msg error"><c:out value="${error}"/></div></c:if>
    <form action="${pageContext.request.contextPath}/register" method="post">
      <label for="fullName">Full Name</label>
      <input type="text" id="fullName" name="fullName" value="<c:out value='${fullName}'/>" required>
      <label for="email">Email Address</label>
      <input type="email" id="email" name="email" value="<c:out value='${email}'/>" required>
      <label for="password">Password</label>
      <input type="password" id="password" name="password" minlength="6" required>
      <label for="contactNumber">Contact Number</label>
      <input type="text" id="contactNumber" name="contactNumber" value="<c:out value='${contactNumber}'/>" required>
      <button class="btn" type="submit">Register</button>
    </form>
    <p>Already registered? <a href="${pageContext.request.contextPath}/login.jsp">Log in</a></p>
  </div>
</body>
</html>
