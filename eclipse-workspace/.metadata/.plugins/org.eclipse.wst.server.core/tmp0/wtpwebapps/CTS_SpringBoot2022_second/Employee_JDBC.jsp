<!--@RequestMapping url pattern "save" -->

<!-- Bcos of update operation,textbox names and pojo class property names

are same as mysql TABLE COLUMN NAMES! -->

<form action="save" method="post">

	Eno : <input type="text" name="eno" /> <br>
	<br> Name : <input type="text" name="ename" /> <br>
	<br> Salary : <input type="text" name="salary" /> <br>
	<br> Dept : <input type="text" name="dept" /> <br>
	<br> <input type="submit" name="submit">

</form>

