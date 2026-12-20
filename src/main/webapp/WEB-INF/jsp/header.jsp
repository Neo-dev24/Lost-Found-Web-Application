<%-- 
    Document   : header
    Created on : 07 Nov 2026, 01:20:56
    Author     : siyan
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Lost and Found Management System</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav>
  <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
  <a href="${pageContext.request.contextPath}/items">View Items</a>
  <a href="${pageContext.request.contextPath}/items?action=add">Report Item</a>
  <a href="${pageContext.request.contextPath}/profile">Profile</a>
  <span class="spacer"></span>
  <a href="${pageContext.request.contextPath}/logout">Logout</a>
</nav>
<div class="container">
<c:if test="${not empty sessionScope.flash}">
  <div class="msg success"><c:out value="${sessionScope.flash}"/></div>
  <c:remove var="flash" scope="session"/>
</c:if>
