import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Scanner;

import org.testng.Assert;

import files.JsonToString;
import files.PayLoad;

public class Basics {
	public static void main(String args[])
	{
		//given = all input details
		//when = Submit the API - resource,http methodss
		//Then = Validate the Responses
		Scanner sc = new Scanner(System.in);
		RestAssured.baseURI = "https://rahulshettyacademy.com";
	  String response = given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json")
		.body(PayLoad.getPayload())
		.when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("APP"))
		.header("Server",equalTo("Apache/2.4.52 (Ubuntu)")).extract().response().asString();
		
		
	  System.out.println("response is "+response);
	  //converting the string into josn 
	  String placeid = JsonToString.rawToJson(response,"place_id");
	  System.out.println("Place Id is "+placeid);
	  
	//Add place -> Update place with new Address -> Get Place to validate if new address is present in response
	  System.out.println("Enter new Address  : ");
	  String Address = sc.next();
	 String successMessageObj =  given().queryParam("key","qaclick123").queryParam("place_id",placeid).header("Content-Type","application/json")
			 .body(PayLoad.changedPayload(placeid,Address))
	  .when().put("maps/api/place/update/json")
	  .then().log().all().extract().response().asString();
	 System.out.println("SuccessMessageObj "+successMessageObj);
	  String neededMsg = "Address successfully updated";
	  String actmsg = JsonToString.rawToJson(successMessageObj,"msg");
	  System.out.println(actmsg.equals(neededMsg));
	  //we can validate above using assertions in the chain itself
	  
	  //Valdidating now by using get place
	  
	 String responseString =  given().log().all().queryParam("key","qaclick123").queryParam("place_id",placeid)
	  .when().get("maps/api/place/get/json")
	  .then().assertThat().statusCode(200).extract().response().asString();
	  System.out.println(responseString);
	  
	  String UpdatedAddress = JsonToString.rawToJson(responseString,"address");
	  System.out.println("UpdatedAddress = "+UpdatedAddress+" Entered Address "+Address);
	  
	  Assert.assertEquals(UpdatedAddress,Address);
	 
	}
}
