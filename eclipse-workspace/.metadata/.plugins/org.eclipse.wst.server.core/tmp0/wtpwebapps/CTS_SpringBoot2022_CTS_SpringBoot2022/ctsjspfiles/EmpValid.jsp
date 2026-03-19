<!-- THIS JSP FILE COMPLETELY DEPENDS ON EmployeeBean_Validation.java -->
<%@taglib prefix="solver_form"
	uri="http://www.springframework.org/tags/form"%>
<head>
<!-- internal css -->
<style>
.myerror {
	color: red
}
</style>
</head>
<!-- all the form values stored in the setter method of empbeanobj -->

<solver_form:form action="callvalid" modelAttribute="empbeanobj">
	<h1>
		Age:
		<solver_form:input path="age" />
		<!-- form:errors displays  ALL THE VALIDATION ERROR MESSAGES! -->
		<solver_form:errors path="age" cssClass="myerror" />
		<br>
		<br> User_Password:
		<solver_form:password path="user_password" />
		<solver_form:errors path="user_password" cssClass="myerror" />
		<br>
		<br> Salary:
		<solver_form:input path="salary" />
		<!-- <input type=text name="salary" -->
		<solver_form:errors path="salary" cssClass="myerror" />
		<br>
		<br> Pincode:
		<solver_form:input path="postal_code" />
		<solver_form:errors path="postal_code" cssClass="myerror" />
		<br>
		<br> Email:
		<solver_form:input path="email_1" />
		<solver_form:errors path="email_1" cssClass="myerror" />
		<br>
		<br> <input type="submit" value="submit">
	</h1>

</solver_form:form>
