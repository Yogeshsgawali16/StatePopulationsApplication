
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ taglib uri="http://www.springframework.org/tags/form"
	prefix="springForm"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Booking Page</title>
<style>
.error {
	​​ color: #ff0000;
	font-style: italic;
	font-weight: bold;
}
​​
</style>
</head>
<body>
	<center>
		<springForm:form modelAttribute="student" action="booking"
			method="POST">
			<h1>Airlines Booking</h1>
			<hr>
			<table>
				<tr>
					<td>Flight list:<br></td>
					<td><springForm:select path="flight">
							<springForm:option value="" label="Select " />
							<springForm:option value="Indigo" label="Indigo" />
							<springForm:option value="Goair" label="Goair" />
							<springForm:option value="vistara" label="vistara" />
							<springForm:option value="Jet" label="Jet" />
						</springForm:select></td>
					<td><springForm:errors path="flight" cssClass="error" /><br>
						<br></td>
				</tr>
				<tr>
					<td>Date:<br></td>
					<td><springForm:input path="date" placeholder="dd-MMM-yyyy" /></td>
					<td><springForm:errors path="date" cssClass="error" /><br>
						<br></td>
				</tr>
				<tr>
					<td>Schedule:<br></td>
					<td><springForm:select path="schedule">
							<springForm:option value="" label="Select " />
							<springForm:option value="7 AM" label="7 AM" />
							<springForm:option value="10 AM" label="10 AM" />
							<springForm:option value="2 PM" label="2 PM" />
							<springForm:option value="5 PM" label="5 PM" />
						</springForm:select></td>
					<td><springForm:errors path="schedule" cssClass="error" /><br>
						<br></td>
				</tr>
				<tr>
					<td>Departure Time & Arrive Time:<br></td>
					<td><springForm:input path="deptandarrivetime" /></td>
					<td><springForm:errors path="deptandarrivetime"
							cssClass="error" /><br> <br></td>
				</tr>
				<tr>
					<td>Departure airport:<br></td>
					<td><springForm:select path="deairport">
							<springForm:option value="" label="Select " />
							<springForm:option value="Pune" label="Pune" />
							<springForm:option value="Goa" label="Goa" />
							<springForm:option value="Nagpur" label="Nagpur" />
							<springForm:option value="Bengaluru" label="Bengaluru" />
						</springForm:select></td>
					<td><springForm:errors path="deairport" cssClass="error" /><br>
						<br></td>
				</tr>

				<tr>
					<td>Arrival airport:<br></td>
					<td><springForm:select path="arriveairport">
							<springForm:option value="" label="Select " />
							<springForm:option value="Pune" label="Pune" />
							<springForm:option value="Goa" label="Goa" />
							<springForm:option value="Nagpur" label="Nagpur" />
							<springForm:option value="Bengaluru" label="Bengaluru" />
						</springForm:select></td>
					<td><springForm:errors path="arriveairport" cssClass="error" /><br>
						<br></td>
				</tr>
				<tr>
					<td>Type of class:<br></td>
					<td><springForm:radiobutton path="typecls" value="Business" />Business
						<springForm:radiobutton path="typecls" value="Economy" />Economy</td>
					<td><springForm:errors path="typecls" cssClass="error" /><br>
						<br></td>
				</tr>
				<tr>
					<td>Cost:<br></td>
					<td><springForm:input path="cost" /></td>
					<td><springForm:errors path="cost" cssClass="error" /><br>
						<br></td>
				</tr>
				<tr>
					<td>No of Tickets:<br></td>
					<td><springForm:input path="tickets" /></td>
					<td><springForm:errors path="tickets" cssClass="error" /><br>
						<br></td>
				</tr>
				<tr>
					<td>Kids if Any:<br></td>
					<td><springForm:radiobutton path="kids" value="Yes" />Yes <springForm:radiobutton
							path="kids" value="No" />No <springForm:radiobutton path="kids"
							value="NA" />NA</td>
					<td><springForm:errors path="kids" cssClass="error" /><br>
						<br></td>
				</tr>
				<tr>
					<td colspan="3"><input type="submit" value="Confirm Booking"></td>
				</tr>
			</table>
		</springForm:form>
	</center>
</body>
</html>



