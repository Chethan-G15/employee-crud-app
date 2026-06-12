<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core"%>

<html>
<head>
    <title>Employees</title>
</head>
<body>

<h2>Employee List</h2>

<table border="1">

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Department</th>
    <th>Salary</th>
</tr>

<c:forEach items="${employees}" var="emp">

<tr>
    <td>${emp.id}</td>
    <td>${emp.name}</td>
    <td>${emp.department}</td>
    <td>${emp.salary}</td>
</tr>

</c:forEach>

</table>

</body>
</html>