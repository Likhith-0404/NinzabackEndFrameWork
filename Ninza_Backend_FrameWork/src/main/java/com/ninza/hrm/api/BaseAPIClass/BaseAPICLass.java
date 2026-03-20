package com.ninza.hrm.api.BaseAPIClass;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.ninza.hrm.api.generic.databaseutility.DatabaseUtility;
import com.ninza.hrm.api.generic.fileutility.FileUtility;
import com.ninza.hrm.api.generic.javaUtility.JavaUtility;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseAPICLass {
	
	public JavaUtility jLib= new JavaUtility();
	public	FileUtility  flib= new FileUtility();
	public	DatabaseUtility  dbLib= new DatabaseUtility();
	
	//make request and response body static if you are performing batch execution by creating seperate classes.
	public RequestSpecification specReqObj;
	public ResponseSpecification specResObj;
	
	@BeforeSuite
	public void configBS() throws SQLException, IOException {
		dbLib.getDatabaseConnection();
		System.out.println("====Connect to DB=====");
		
		RequestSpecBuilder builder=  new RequestSpecBuilder();
		builder.setContentType(ContentType.JSON);
		builder.setBaseUri(flib.getDataFromPropertiesFile("BASE_Uri"));
		specReqObj=builder.build();
		
		ResponseSpecBuilder resBuilder= new ResponseSpecBuilder();
		resBuilder.expectContentType(ContentType.JSON);
		specResObj=resBuilder.build();
	}
	
	@AfterSuite
	public void configAS() throws SQLException{
		dbLib.closeDatabaseConnection();
		System.out.println("===connection closed====");
	}
}
