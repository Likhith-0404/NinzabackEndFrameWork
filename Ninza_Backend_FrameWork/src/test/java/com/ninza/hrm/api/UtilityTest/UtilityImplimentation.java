package com.ninza.hrm.api.UtilityTest;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.sql.SQLException;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.api.BaseAPIClass.BaseAPICLass;
import com.ninza.hrm.api.BusinessUtilityOrPOJO.EmployeePOJO;
import com.ninza.hrm.api.BusinessUtilityOrPOJO.ProjectPojo;
import com.ninza.hrm.api.generic.databaseutility.DatabaseUtility;
import com.ninza.hrm.api.generic.fileutility.FileUtility;
import com.ninza.hrm.api.generic.javaUtility.JavaUtility;
import com.ninza.hrm.constants.endpoints.IEndPoint;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UtilityImplimentation extends BaseAPICLass{
	String projectName;
	ProjectPojo pobj;
	String UserName;
	
	
	//API-01
		@Test
	public void addSingleProjectWithCreatedTest() throws SQLException, IOException 
	{	
		
		String expSuccessMsg="Successfully Added";
		 projectName="ABB_"+jLib.getRandomNumber();
		//String BaseURI=flib.getDataFromPropertiesFile("BASE_Uri");
		
		pobj=new ProjectPojo("Likhith",projectName ,0 ,"Created" );
		
		//verify the projectName in API layer
		Response resp = given()
			.spec(specReqObj)
			.body(pobj)
			.when().post(IEndPoint.AddProj);
			
		
		resp.then()
			.assertThat().statusCode(201)
			.assertThat().time(Matchers.lessThan(3000L))
			.spec(specResObj)
			.log().all();
		
			String actMsg=resp.jsonPath().get("msg");
			Assert.assertEquals(expSuccessMsg, actMsg);
			
			
			//verify the projectName in DB Layer
			
			boolean flag = dbLib.executeQuiryVerifyAndGetData("select * from project", 4, projectName);
			Assert.assertTrue(flag,"project in DB is not verified");
		
			
		}

	//Api=02
		@Test(dependsOnMethods = "addSingleProjectWithCreatedTest")
	public void createDuplicateProject() throws IOException {
			
		//String BaseURI=flib.getDataFromPropertiesFile("BASE_Uri");	
		
		given()
		.spec(specReqObj)
		.body(pobj)
		.when().post(IEndPoint.AddProj)
		.then().assertThat().statusCode(409)
		.spec(specResObj)
		.log().all();
	}
		
		//API-03
		@Test
		public void addEmployeeTest() throws SQLException, IOException 
		{
			
		//	String BaseURI=flib.getDataFromPropertiesFile("BASE_Uri");
			projectName="Airtel_"+jLib.getRandomNumber();
			UserName= "User"+jLib.getRandomNumber();
			
		pobj=new ProjectPojo("Likhith",projectName ,0 ,"Created" );
			
			//verify the projectName in API layer
			Response resp = given()
				.spec(specReqObj)
				.body(pobj)
				.when().post(IEndPoint.AddProj);
			
			resp.then()
				.spec(specResObj)
				.log().all();
			
			// role must be selected from swagger only
			EmployeePOJO  epojo=new EmployeePOJO("ROLE_ADMIN", "04-04-1992", "abc@gmail.com", UserName, 10, "9876556232", projectName, "ROLE_ADMIN", UserName);
					given()
					.spec(specReqObj)
					.body(epojo)
					.when().post(IEndPoint.AddEmp)
					.then()
					.assertThat().statusCode(201)
					.time(Matchers.lessThan(3000L))
					.spec(specResObj)
					.log().all();
					
					
					//verify the projectName in DB Layer
			
					boolean flag = dbLib.executeQuiryVerifyAndGetData("select * from employee", 5, UserName);
					Assert.assertTrue(flag,"Employee in DB");
				
			}
		
		//API-04
		@Test
		public void addEmployeeWithoutEmail() throws SQLException, IOException {
			
			//String BaseURI=flib.getDataFromPropertiesFile("BASE_Uri");
				projectName="Airtel_"+jLib.getRandomNumber();
				UserName= "User"+jLib.getRandomNumber();
				
			pobj=new ProjectPojo("Likhith",projectName ,0 ,"Created" );
				
				//verify the projectName in API layer
	Response resp = given()
					.spec(specReqObj)	
					.body(pobj)
					.when().post(IEndPoint.AddProj);
				
				resp.then()
					.spec(specResObj)
					.log().all();
				
				EmployeePOJO  epojo=new EmployeePOJO("ROLE_ADMIN", "04-04-1992", "", UserName, 10, "9876556232", projectName, "ROLE_ADMIN", UserName);
						given()
						.spec(specReqObj)
						.body(epojo)
						.when().post(IEndPoint.AddEmp)
						.then()
						.assertThat().statusCode(500)
						.spec(specResObj)
						.log().all();
		}
		
		
}
