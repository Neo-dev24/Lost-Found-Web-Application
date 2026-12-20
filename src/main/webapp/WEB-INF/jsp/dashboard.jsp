<%-- 
    Document   : dashboard
    Created on : 07 Nov 2026, 01:21:58
    Author     : siyan
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="header.jsp" %>
<div class="card">
  <h2>Welcome, <c:out value="${sessionScope.user.fullName}"/>!</h2>
  <div class="stats">
    <div class="stat"><div class="num">${totalItems}</div>Total Reported Items</div>
    <div class="stat"><div class="num">${unclaimedItems}</div>Unclaimed Items</div>
    <div class="stat"><div class="num">${claimedItems}</div>Claimed Items</div>
  </div>
  <p>
    <a class="btn" href="${pageContext.request.contextPath}/items">View Items</a>
    <a class="btn" href="${pageContext.request.contextPath}/items?action=add">Report an Item</a>
    <a class="btn" href="${pageContext.request.contextPath}/profile">My Profile</a>
  </p>
</div>
<%@ include file="footer.jsp" %>