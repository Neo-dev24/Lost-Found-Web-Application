<%-- 
    Document   : itemForm
    Created on : 07 Nov 2026, 01:23:04
    Author     : siyan
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="header.jsp" %>
<div class="card" style="max-width:600px;margin:auto;">
  <h2><c:out value="${formTitle}"/></h2>
  <c:if test="${not empty error}"><div class="msg error"><c:out value="${error}"/></div></c:if>

  <form action="${pageContext.request.contextPath}/items" method="post">
    <input type="hidden" name="action" value="save">
    <input type="hidden" name="itemId" value="${item.itemId}">

    <label>Item Name</label>
    <input type="text" name="itemName" value="<c:out value='${item.itemName}'/>" required>

    <label>Item Type</label>
    <select name="itemType" required>
      <c:forTokens items="Electronic,Personal Item,Clothing,Other" delims="," var="t">
        <option value="${t}" ${item.itemType == t ? 'selected' : ''}>${t}</option>
      </c:forTokens>
    </select>

    <label>Description</label>
    <textarea name="description" rows="3"><c:out value="${item.description}"/></textarea>

    <label>Location</label>
    <input type="text" name="location" value="<c:out value='${item.location}'/>" required>

    <label>Date Reported</label>
    <input type="date" name="dateReported" value="${item.dateReported}" required>

    <label>Report Type</label>
    <select name="reportType" required>
      <option value="Lost"  ${item.reportType == 'Lost'  ? 'selected' : ''}>Lost</option>
      <option value="Found" ${item.reportType == 'Found' ? 'selected' : ''}>Found</option>
    </select>

    <c:if test="${item.itemId == 0}">
      <p><small>Status will be set to <b>Unclaimed</b> automatically.</small></p>
    </c:if>

    <button class="btn" type="submit">Save</button>
    <a class="btn red" href="${pageContext.request.contextPath}/items">Cancel</a>
  </form>
</div>
<%@ include file="footer.jsp" %>