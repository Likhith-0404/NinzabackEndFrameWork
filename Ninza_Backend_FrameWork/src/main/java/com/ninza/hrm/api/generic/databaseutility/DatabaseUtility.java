package com.ninza.hrm.api.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;
import com.ninza.hrm.api.generic.fileutility.FileUtility;

public class DatabaseUtility {
	FileUtility flib= new FileUtility();
	
	public static Connection conn;
	
	public void getDatabaseConnection(String url, String username, String password) throws SQLException 
	{
		
		try {
		Driver d=new Driver();
		DriverManager.registerDriver(d);
		conn =DriverManager.getConnection(url,username,password);
		}catch(Exception e){}
	}
	
	//if we are using only one database we can hardcode url,un and pwd
	public void getDatabaseConnection() throws SQLException {
		
		try {
		Driver d=new Driver();
		DriverManager.registerDriver(d);
		conn =DriverManager.getConnection(flib.getDataFromPropertiesFile("DB_Url"),flib.getDataFromPropertiesFile("DB_UserName"),flib.getDataFromPropertiesFile("DB_Password"));
		}catch(Exception e){}
	}

			
		
	public void closeDatabaseConnection() throws SQLException {
		try{conn.close();
			
		}catch(Exception e) {
			//handle exception
		}
	}
	
	public boolean executeQuiryVerifyAndGetData(String query, int columnIndex, String expectedData) throws SQLException {
		boolean flag=false;
		ResultSet result = conn.createStatement().executeQuery(query);
		
		while(result.next()) {
			if(result.getString(columnIndex).equals(expectedData)) {
				flag=true;
				
				break;
			}
		}
		if(flag) {
			System.out.println(expectedData+"==>  data verified in DB Table");
			return true;
		}
		else {
			System.out.println(expectedData+"==> data not verified in DB Table");
			return false;
		}
	}
	
}
