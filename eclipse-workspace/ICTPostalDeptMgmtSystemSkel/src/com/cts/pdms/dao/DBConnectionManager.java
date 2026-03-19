package com.cts.pdms.dao;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import com.cts.pdms.exception.PostalDeptMgmtException;

public class DBConnectionManager {

	 
	 private static Connection con = null;
	 private static DBConnectionManager instance;
	public  DBConnectionManager()  throws PostalDeptMgmtException
	{
		FileInputStream fis=null;
		 
		// TYPE YOUR CODE HERE
		try {
			fis = new FileInputStream("database.properties");
			Properties properties = new Properties();
			properties.load(fis);
			Class.forName(properties.getProperty("drivername"));
			con = DriverManager.getConnection(properties.getProperty("url"), properties.getProperty("username"), properties.getProperty("password"));
		} catch(Exception e) {
			//System.out.println("Connection : "+e);
			throw new PostalDeptMgmtException();
		}
		
		
        //return con;
	}
	public static DBConnectionManager getInstance() throws PostalDeptMgmtException {
		
		// TYPE YOUR CODE HERE
		instance = new DBConnectionManager();

		return instance;
	}
	public Connection getConnection() {
		
		// TYPE YOUR CODE HERE
		
		return con;
	}
}
