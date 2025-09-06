package userSerializationAndDeserialization;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;

public class User_SerializationAndDeserialization {
	@Test
	public void user_SerializationAndDeserialization() throws JsonProcessingException {
	
	User user = new User();
	
    user.setUserfirstname("Korim");
    user.setUserlastname("Mia");
    user.setEmail("korimmia123@gmail.com");
    user.setPassword("3564455");
    user.setPhone("+091733278");

//convert employee class object to JSON payload
//Serialization is the process of converting a JAVA Object into RequestBody (Pay_load)
  	ObjectMapper objMapper = new ObjectMapper();
  	String userJSON = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(user);
  	
  	System.out.println(userJSON);
  	
  	
  	Response response = RestAssured.given()
  				.contentType(ContentType.JSON)
  				.body(userJSON)
  				.when()
  				.post("https://httpbin.org/post");
  				
  	response.prettyPrint();
  	
 //valid status code 		
  	Assert.assertEquals(response.statusCode(), 200);
 
 // Convert JSON String (userJSON) to Class object (user)
 //Deserialization is the process of converting ResponseBody back to JAVA Object 		
  
		   User user1 = objMapper.readValue(userJSON, User.class);
		   
		   Assert.assertEquals(user1.getUserfirstname() , "Korim");
		   Assert.assertEquals(user1.getEmail() , "korimmia123@gmail.com");
  

	}
}