<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>



<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<html>

<head>

<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

<title>Registration</title>

</head>

<body>
<center>
<h1>Airlines Booking</h1>
<hr>
</center>
	<form:form action="register" modelAttribute="student" method="post">

		<table align="center">

			<tr>

				<td><form:label path="firstName">First Name : <br><br></form:label></td>

				<td><form:input path="firstName" name="firstName"
						id="firstName" /><br><br></td>

			</tr>

			<tr>

				<td><form:label path="lastName">Last Name : <br><br> </form:label></td>

				<td><form:input path="lastName" name="lastName" id="lastName" /> <br><br></td>

			</tr>
			<tr>

				<td><form:label path="userName">User Id  <br><br></form:label></td>

				<td><form:input path="userName" name="userName" id="userName" /> <br><br></td>

			</tr>

			<tr>

				<td><form:label path="phoneNo">Phone No :  <br><br></form:label></td>

				<td><form:input path="phoneNo" name="phoneNo" id="phoneNo" /> <br><br></td>

			</tr>

			<tr>

				<td><form:label path="address">Address :  <br><br></form:label></td>

				<td><form:input path="address" name="address" id="address" /> <br><br></td>

			</tr>

			<tr>

				<td><form:label path="aadharNo">Aadhar Number :  <br><br></form:label></td>

				<td><form:input path="aadharNo" name="aadharNo" id="aadharNo" /> <br><br></td>

			</tr>

			<tr>

				<td><form:label path="password">Password : <br><br></form:label></td>

				<td><form:password path="password" name="password"
						id="password" /> <br><br></td>

			</tr>

			<tr>

				<td><form:label path="conPassword">Confirm Password : <br><br></form:label></td>

				<td><form:password path="conPassword" name="conPassword"
						id="conPassword" /> <br><br></td>

			</tr>

			<tr>

				<td><form:label path="email">Email : <br><br></form:label></td>

				<td><form:input path="email" name="email" id="email" /> <br><br></td>

			</tr>

			<tr>

				<td></td>

				<td><form:button id="register" name="register">Register</form:button></td>

			</tr>

			<tr></tr>

			<tr>

				<td></td>

				<td><a href="login">Login Page</a></td>
				

			</tr>

		</table>

	</form:form>

</body>

</html>











