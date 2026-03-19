<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="solver"%>



<h1>Employees List</h1>

<table border="3" width="20%">

	<tr>
		<th>Eno</th>
		<th>Name</th>
		<th>Salary</th>
		<th>Dept</th>
		<th>Delete</th>
		<th>Edit</th>
	</tr>

	<!-- emplist is the model attribute name! -->

	<!-- JSTL FOR EACH TAG -->

	<solver:forEach var="i" items="${emplist}">

		<tr>

			<!-- model or pojo class properties! -->

			<td>${i.eno}</td>

			<td>${i.ename}</td>

			<td>${i.salary}</td>

			<td>${i.dept}</td>

			<!-- delete operation:: onclick is the javascript event-->

			<td><a href="deleteemps/${i.eno}"
				onclick="return confirm('Are you sure to delete this record?')">DeleteRecord</a></td>

			<td><a href="editemp/${i.eno}">Edit</a></td>

		</tr>

	</solver:forEach>

</table>



















