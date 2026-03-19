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

 <h3>Challan details for Vehicle Number ${vehicle.getVehicleNumber()}</h3>

 <br>

 <sf:form action="payChallanAmount" name="form" method = "POST" modelAttribute = "vehicle">

 <table>

  <tr>

  <td><label for="vehicleName">Vehicle Name:</label></td>

  <td><sf:input path="vehicleName" name="vehicleName"

   id="vehicleName" value = "${vehicle.getVehicleName()}"/></td>

  </tr>

  <tr>

  <td><label for="challanAmount">Challan Amount:</label></td>

  <td><sf:input path="challanAmount" name="challanAmount"

   id="challanAmount" value = "${vehicle.getChallanAmount()}"/></td>

  </tr>

  <tr>

  <td><sf:input path="vehicleNumber" type = "hidden" name="vehicleNumber"

   id="vehicleNumber" value = "${vehicle.getVehicleNumber()}"/></td>

  </tr>

  <tr>

  <td><input type="submit" name="submit" id="submit"

   value="Pay Now" /></td>

  </tr>

 </table>

 </sf:form>

</body>

</html>







