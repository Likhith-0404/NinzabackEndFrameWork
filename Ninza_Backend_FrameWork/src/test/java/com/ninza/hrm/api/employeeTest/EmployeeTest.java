package com.ninza.hrm.api.employeeTest;

import static io.restassured.RestAssured.given;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.jdbc.Driver;
import com.ninza.hrm.api.BusinessUtilityOrPOJO.EmployeePOJO;
import com.ninza.hrm.api.BusinessUtilityOrPOJO.ProjectPojo;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class EmployeeTest {
	
	ProjectPojo pobj;
	
	//API-03
	@Test
	public void addEmployeeTest() throws SQLException {
		Random rand= new Random();
		int ran = rand.nextInt(5000);
		
		String projectName="Airtel_"+ran;
		String UserName= "User"+ran;
		
	pobj=new ProjectPojo("Likhith",projectName ,0 ,"Created" );
		
		//verify the projectName in API layer
		Response resp = given().contentType(ContentType.JSON)
			.body(pobj)
			.when().post("http://49.249.28.218:8091/addProject");
		
		resp.then()
			.log().all();
		// role must be selected from swagger only
		EmployeePOJO  epojo=new EmployeePOJO("ROLE_ADMIN", "04-04-1992", "abc@gmail.com", UserName, 10, "9876556232", projectName, "ROLE_ADMIN", UserName);
				given().contentType(ContentType.JSON)
				.body(epojo)
				.when().post("http://49.249.28.218:8091/employees")
				.then().assertThat().contentType(ContentType.JSON)
				.assertThat().statusCode(201)
				.time(Matchers.lessThan(3000L)).log().all();
				
				
				//verify the projectName in DB Layer
				
				boolean flag= false;
				
					Driver  d= new Driver();
					DriverManager.registerDriver(d);
					Connection conn =DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm","root@%","root");
					ResultSet result = conn.createStatement().executeQuery("select * from employee");
					
					while(result.next()) {
						if(result.getString(5).equals(UserName)) {
							flag=true;
							break;
						}
					}
					conn.close();
					Assert.assertTrue(flag,"Employee in DB");
				}
	
	//API-04
	@Test
	public void addEmployeeWithoutEmail() throws SQLException {
			Random rand= new Random();
			int ran = rand.nextInt(5000);
			
			String projectName="Airtel_"+ran;
			String UserName= "User"+ran;
			
		pobj=new ProjectPojo("Likhith",projectName ,0 ,"Created" );
			
			//verify the projectName in API layer
			Response resp = given().contentType(ContentType.JSON)
				.body(pobj)
				.when().post("http://49.249.28.218:8091/addProject");
			
			resp.then()
				.log().all();
			
			EmployeePOJO  epojo=new EmployeePOJO("ROLE_ADMIN", "04-04-1992", "", UserName, 10, "9876556232", projectName, "ROLE_ADMIN", UserName);
					given().contentType(ContentType.JSON)
					.body(epojo)
					.when().post("http://49.249.28.218:8091/employees")
					.then().assertThat().contentType(ContentType.JSON)
					.assertThat().statusCode(500)
					.log().all();
	}
	
	
	
}
