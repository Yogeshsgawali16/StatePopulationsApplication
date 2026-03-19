

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" isELIgnored="false"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>





<html>

<head>

<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

<title>Insert title here</title>

</head>

<body>

	<center>

		<h1>Airlines Booking</h1>
		<hr>

		<H1>Report</H1>

		<table border="1">

			<tr>

				<th>bookid</th>

				<th>flight</th>

				<th>date</th>

				<th>schedule</th>

				<th>deptandarrivetime</th>

				<th>deairport</th>

				<th>arriveairport</th>

				<th>typecls</th>

				<th>cost</th>

				<th>tickets</th>

				<th>kids</th>

			</tr>

			<c:forEach items="${list}" var="c">

				<tr>

					<td><c:out value="${c.bookid}" /></td>

					<td><c:out value="${c.flight}" /></td>

					<td><c:out value="${c.date}" /></td>

					<td><c:out value="${c.schedule}" /></td>

					<td><c:out value="${c.deptandarrivetime}" /></td>

					<td><c:out value="${c.deairport}" /></td>

					<td><c:out value="${c.arriveairport}" /></td>

					<td><c:out value="${c.typecls}" /></td>

					<td><c:out value="${c.cost}" /></td>

					<td><c:out value="${c.tickets}" /></td>

					<td><c:out value="${c.kids}" /></td>


				</tr>

			</c:forEach>

		</table>

		<br> <br>

	</center>

</body>

</html>



