package com.ninza.hrm.api.generic.fileutility;

import java.io.IOException;
import java.util.List;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class JsonUtils {
	FileUtility flib= new FileUtility();
	
	public String getDataOnJsonPath(Response resp, String jsonXpath) {
		List<Object> list = JsonPath.read(resp.asString(), jsonXpath);
		return list.get(0).toString();
		
	}
	
	// for fetching data from xml response
	public String getDataOnXmlXpath(Response resp, String XmlXpath) {
		return resp.xmlPath().get(XmlXpath);
		
	}
	
	public boolean verifyDataOnJsonPath(Response resp, String jsonXpath, String expectedData) {
		List<Object> list = JsonPath.read(resp.asString(), jsonXpath);
		boolean flag= false;
		for (Object str : list) 
		{
			if(str.equals(expectedData)) {
				System.out.println(expectedData+"is available==PASS");
				flag= true;
			}
			else if (flag==false) {
				System.out.println(expectedData+"is not availablle==fail");
			}	
		}
		return flag;
		
	}
	// for oauth 2.0
	public String getAccessToken() throws IOException {
		
		Response resp = given().formParam("client_id", flib.getDataFromPropertiesFile("Client_Id"))
								.formParam("client_secret", flib.getDataFromPropertiesFile("Client_Secret"))
								.formParam("grant_type", "client_credentials")
								.when().post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
								resp.then().log().all();
								
				//capture data from response
				String token=resp.jsonPath().get("access_token");
				return token;
	}
}
