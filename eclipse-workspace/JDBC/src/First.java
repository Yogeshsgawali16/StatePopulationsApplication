import java.sql.Connection;

import java.sql.DriverManager;

import java.sql.Statement;

public class First {

	public static void main(String[] args) throws Exception

	{

		// Make DBMS Connection

		Class.forName("com.mysql.cj.jdbc.Driver");

		String url = "jdbc:mysql://localhost:3306/aj14";

		Connection con = DriverManager.getConnection(url, "root", "root");

		System.out.println(con);

		System.out.println("connected succesfully");

		// Insert tuple into Student table

		Statement st = con.createStatement();

		String query = "insert into Person values(45,'yogesh',78)";

		int i = st.executeUpdate(query);

		// print success if query is executed successfully

		if (i > 0)

			System.out.println("success");

	}

}
