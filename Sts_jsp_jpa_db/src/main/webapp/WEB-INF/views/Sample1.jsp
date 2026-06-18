<%@ page import="java.util.List" %>
<%@ page import="com.example.demo.Employee" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display</title>
</head>
<body>

<h1>Employee Data</h1>

<table border="1">

<tr>
	<th>ID</th>
	<th>Name</th>
	<th>Salary</th>
	<th>designation</th>
	<th>Location</th>
</tr>

<%

List<employee> list =
(List<employee>)request.getAttribute("data");

for(Employee e : list){

%>

<tr>

	<td><%= e.getId() %></td>
	<td><%= e.getName() %></td>
	<td><%= e.getSalary() %></td>
	<td><%= e.getDesignation() %></td>
	<td><%= e.getLocation() %></td>

</tr>

<%
}
%>

</table>

</body>
</html>