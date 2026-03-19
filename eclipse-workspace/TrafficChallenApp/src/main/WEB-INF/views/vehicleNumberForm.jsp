<%@ page language="java" contentType="text/html; charset=ISO-8859-1"

 pageEncoding="ISO-8859-1"%>

<%@ taglib prefix="sf" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="ISO-8859-1">

<title>Insert title here</title>

</head>

<body>

 <h1>TRAFFIC CHALLAN APPLICATION</h1>

 <br>

 <h3>CHECK YOUR CHALLAN DUE HERE</h3>

 <br>

 <sf:form action="showChallanAmount" name="form" method = "POST" modelAttribute = "vehicle">

 <table>

  <tr>

  <td><label for="vehicleNumber">Vehicle Number:</label></td>

  <td><sf:input path="vehicleNumber" name="vehicleNumber" id="vehicleNumber" /></td>

  </tr>

  <tr>

  <td><input type="submit" name="submit" id="submit"	value="Submit" /></td>

  </tr>

 </table>

 </sf:form>

</body>

</html>

