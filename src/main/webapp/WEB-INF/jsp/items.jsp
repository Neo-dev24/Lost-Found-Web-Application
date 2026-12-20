<%-- 
    Document   : items
    Created on : 07 Nov 2026, 01:22:25
    Author     : siyan
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="header.jsp" %>
<div class="card">
  <h2>Lost and Found Items</h2>

  <form class="search" action="${pageContext.request.contextPath}/items" method="get">
    <input type="hidden" name="action" value="search">
    <div><label>Item Name</label><input type="text" name="name" value="<c:out value='${searchName}'/>"></div>
    <div><label>Location</label><input type="text" name="location" value="<c:out value='${searchLocation}'/>"></div>
    <button class="btn" type="submit">Search</button>
    <a class="btn" href="${pageContext.request.contextPath}/items">Clear</a>
  </form>

  <div class="table-wrap">
  <table>
    <tr>
      <th>Item</th><th>Type</th><th>Description</th><th>Location</th><th>Date Reported</th>
      <th>Report Type</th><th>Status</th><th>Claim Deadline</th><th>Actions</th>
    </tr>
    <c:forEach var="i" items="${items}">
      <tr>
        <td><c:out value="${i.itemName}"/></td>
        <td><c:out value="${i.itemType}"/></td>
        <td><c:out value="${i.description}"/></td>
        <td><c:out value="${i.location}"/></td>
        <td>${i.dateReported}</td>
        <td>${i.reportType}</td>
        <td><span class="badge ${i.status}">${i.status}</span></td>
        <td><c:choose>
              <c:when test="${i.reportType == 'Found'}">${i.claimDeadline}</c:when>
              <c:otherwise>-</c:otherwise>
            </c:choose></td>
        <td>
          <a class="btn small" href="${pageContext.request.contextPath}/items?action=edit&id=${i.itemId}">Edit</a>
          <c:if test="${i.status == 'Unclaimed'}">
            <form class="inline" action="${pageContext.request.contextPath}/items" method="post">
              <input type="hidden" name="action" value="claim">
              <input type="hidden" name="id" value="${i.itemId}">
              <button class="btn small green" type="submit">Mark Claimed</button>
            </form>
          </c:if>
          <form class="inline" action="${pageContext.request.contextPath}/items" method="post"
                onsubmit="return confirm('Delete this item?');">
            <input type="hidden" name="action" value="delete">
            <input type="hidden" name="id" value="${i.itemId}">
            <button class="btn small red" type="submit">Delete</button>
          </form>
        </td>
      </tr>
    </c:forEach>
    <c:if test="${empty items}">
      <tr><td colspan="9">No items found.</td></tr>
    </c:if>
  </table>
  </div>
</div>
<%@ include file="footer.jsp" %>
