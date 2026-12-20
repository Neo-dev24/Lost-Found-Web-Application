<%-- 
    Document   : profile
    Created on : 07 Nov 2026, 01:23:20
    Author     : siyan
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="header.jsp" %>
<div class="card" style="max-width:500px;margin:auto;">
  <h2>My Profile</h2>
  <c:if test="${not empty error}"><div class="msg error"><c:out value="${error}"/></div></c:if>
  <c:if test="${not empty success}"><div class="msg success"><c:out value="${success}"/></div></c:if>

  <form action="${pageContext.request.contextPath}/profile" method="post">
    <label>Full Name</label>
    <input type="text" name="fullName" value="<c:out value='${sessionScope.user.fullName}'/>" required>
    <label>Email Address</label>
    <input type="email" name="email" value="<c:out value='${sessionScope.user.email}'/>" required>
    <label>Contact Number</label>
    <input type="text" name="contactNumber" value="<c:out value='${sessionScope.user.contactNumber}'/>" required>
    <label>New Password (leave blank to keep the current one)</label>
    <input type="password" name="password" minlength="6">
    <button class="btn" type="submit">Update Profile</button>
  </form>
</div>
<%@ include file="footer.jsp" %>
