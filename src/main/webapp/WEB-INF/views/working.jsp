<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Phu
  Date: 2025/11/27
  Time: 21:30
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>All Working</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/Controller/search" method="get">
    <input
        type="text"
        name="keyword"
        value="${keyword}"
    />
    <button type="submit">Search</button>
    <a href="<%=request.getContextPath()%>/Controller/findAll">All</a>
</form>
    <table border="1">
        <thead>
        <tr>
            <th>No</th>
            <th>Id</th>
            <th>Work Name</th>
            <th>Person Name</th>
            <th>Start Date</th>
            <th>Duration</th>
            <th>Duration Unit</th>
            <th>Description</th>
            <th>Process</th>
            <th>Image</th>
            <th>Status</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
            <c:forEach items="${workings}" var="working" varStatus="loop">
                <tr>
                    <td>${loop.index+1}</td>
                    <td>${working.id}</td>
                    <td>${working.workingName}</td>
                    <td>${working.personName}</td>
                    <td>${working.startDate}</td>
                    <td>${working.duration}</td>
                    <td>${working.durationUnit}</td>
                    <td>${working.workingDescription}</td>
                    <td>${working.workingProcess}</td>
                    <td>${working.workingImage}</td>
                    <td>${working.status?"Active":"Inactive"}</td>
                    <td>
                        <a href="<%=request.getContextPath()%>/Controller/delete?id=${working.id}">Delete</a>
                        <a href="<%=request.getContextPath()%>/Controller/initUpdate?id=${working.id}">Update</a>
                    </td>
                </tr>
            </c:forEach>
            <a href="<%=request.getContextPath()%>/Controller/initCreate">Create</a>
        </tbody>
    </table>
</body>
</html>
