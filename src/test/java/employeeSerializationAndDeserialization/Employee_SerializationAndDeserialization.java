package employeeSerializationAndDeserialization;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;

public class Employee_SerializationAndDeserialization {
	
	@Test
	public void employee_serializationAndDeserialization() throws JsonProcessingException  { 
	Employee emp= new Employee();
	
	emp.setFirstname("Maria");
	emp.setLastname("Hossain");
	emp.setGender("Femail");
	emp.setAge(30);
	emp.setSalary(96000.50);
//Serialization is the process of converting a JAVA Object into RequestBody (Pay_load)
//convert employee class object to JSON payload//Serialization
	ObjectMapper objMapper = new ObjectMapper();
	String employeeJSON = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(emp);
	
	System.out.println(employeeJSON);
	
	
	Response response = RestAssured.given()
				.contentType(ContentType.JSON)
				.body(employeeJSON)
				.when()
				.post("https://httpbin.org/post");
	
	response.prettyPrint();
				
	//valid status code 		
  	Assert.assertEquals(response.statusCode(), 200);
 
 // Convert JSON String (userJSON) to Class object (user)
 //Deserialization is the process of converting ResponseBody back to JAVA Object 		
		   
		   Employee emp1 = objMapper.readValue(employeeJSON, Employee.class);
		   
		   Assert.assertEquals(emp1.getFirstname() , "Maria");
		   Assert.assertEquals(emp1.getLastname() , "Hossain");

	}

}
