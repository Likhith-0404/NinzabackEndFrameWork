package com.ninza.hrm.api.projectTest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.jdbc.Driver;
import com.ninza.hrm.api.BusinessUtilityOrPOJO.ProjectPojo;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CreateProjectAndDuplicateProject {
		ProjectPojo pobj;
		
	//API-01
		@Test
	public void addSingleProjectWithCreatedTest() throws SQLException 
	{
		
		Random rand= new Random();
		int	ran=rand.nextInt(5000);
		
		String expSuccessMsg="Successfully Added";
		String projectName="ABB_"+ran;
		
		pobj=new ProjectPojo("Likhith",projectName ,0 ,"Created" );
		
		//verify the projectName in API layer
		Response resp = given().contentType(ContentType.JSON)
			.body(pobj)
			.when().post("http://49.249.28.218:8091/addProject");
		
		resp.then()
			.assertThat().statusCode(201)
			.assertThat().contentType(ContentType.JSON)
			.assertThat().time(Matchers.lessThan(3000L))
			.log().all();
		
			String actMsg=resp.jsonPath().get("msg");
			Assert.assertEquals(expSuccessMsg, actMsg);
			
			
			//verify the projectName in DB Layer
		
		boolean flag= false;
		
			Driver  d= new Driver();
			DriverManager.registerDriver(d);
			Connection conn =DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm","root@%","root");
			ResultSet result = conn.createStatement().executeQuery("select * from project");
			
			while(result.next()) {
				if(result.getString(4).equals(projectName)) {
					flag=true;
					break;
				}
			}
			conn.close();
			Assert.assertTrue(flag,"project in DB is not verified");
		}
	
	//Api=02
		@Test(dependsOnMethods = "addSingleProjectWithCreatedTest")
	public void createDuplicateProject() {
		given().contentType(ContentType.JSON)
		.body(pobj)
		.when().post("http://49.249.28.218:8091/addProject")
		.then().assertThat().statusCode(409)
		.log().all();
	}
	
}
