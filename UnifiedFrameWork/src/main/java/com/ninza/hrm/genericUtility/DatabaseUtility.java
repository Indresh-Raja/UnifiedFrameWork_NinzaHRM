package com.ninza.hrm.genericUtility;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.Test;

import com.mysql.jdbc.Driver;


public class DatabaseUtility {
	FileUtility flib=new FileUtility(); 
	Driver driver;
	String dataBaseURI;
	Connection con;
	public Connection connectToDataBase() throws SQLException, IOException
	{
		
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
	 con = DriverManager.getConnection(flib.getDataFromPropertyFile("dbUrl"),flib.getDataFromPropertyFile("db_Username"),flib.getDataFromPropertyFile("db_password"));
		return con;
	}

	public String getDataFromDataBase(String excepted) throws SQLException, IOException {
		String res =null;
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
		Connection con = DriverManager.getConnection(flib.getDataFromPropertyFile("dbUrl"),flib.getDataFromPropertyFile("db_Username"),flib.getDataFromPropertyFile("db_password"));
		Statement 	statement=con.createStatement();
		ResultSet result = statement.executeQuery("select * from project;");
		while(result.next()) {
			if(result.getString(1).equals(excepted)) {
				res = result.getString(1)+"\t"+result.getString(2)+"\t"+result.getString(3)+"\t"+result.getString(4)+"\t"+result.getString(5)+"\t"+result.getString(6); 
			}
		}
		return res;

	}
	
	public ResultSet getDataFromDB() throws SQLException, IOException {
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
		Connection con = DriverManager.getConnection(flib.getDataFromPropertyFile("dbUrl"),flib.getDataFromPropertyFile("db_Username"),flib.getDataFromPropertyFile("db_password"));
		Statement 	statement=con.createStatement();
		ResultSet result = statement.executeQuery("select * from project;");
		return result;
	}
	
	public int executeNonSelectQuery(String query) throws SQLException {
		int result=0;
		try {
		Statement stat = con.createStatement();
		result = stat.executeUpdate(query);
		}catch(Exception e) {}
		return result;
	}
	
	public void closeDataBase() throws SQLException, IOException 
	{
		Connection con = connectToDataBase();
		con.close();
	}
}
