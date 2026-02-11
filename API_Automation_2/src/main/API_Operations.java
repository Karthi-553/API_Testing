package main;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class API_Operations {
	public API_Operations(String baseUrI)
	{
		RestAssured.baseURI = "http://216.10.245.166";
	}
	
	public String postMethod(String payload,String post_resource_url)
	{
		String response = given().log().all().headers("Content-Type","application/json")
				.body(payload)
				.when().post(post_resource_url)
				.then().log().all().assertThat().statusCode(200).body("Msg", equalTo("successfully added")).extract().response().asString();
		return response;
				
	}
	
	public String getBooksByAuthorName(String author,String get_resource_url)
	{
		String response = given().log().all().queryParam("AuthorName", author)
		.when().get(get_resource_url)
		.then().log().all().assertThat().statusCode(200).header("Server","Apache").extract().response().asString();
		
		return response;
	}
	
	public String getBooksById(String id,String get_resource_url)
	{
		String response = given().log().all().queryParam("id",id)
		.when().get(get_resource_url)
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		return response;
	}
	
	public String deleteBook(String del_payload,String del_resource_url)
	{
		String response = given().log().all().body(del_payload)
		.when().delete(del_resource_url)
		.then().log().all().assertThat().statusCode(200).body("msg",equalTo("book is successfully deleted"))
		.extract().response().asString();
		return response;
	}
	
	
	public static String getPayload(String bookName,String isbn,String aisle,String author)
	{
		return "{\r\n"
				+ "    \"name\":\""+bookName+"\",\r\n"
				+ "    \"isbn\":\""+isbn+"\",\r\n"
				+ "    \"aisle\":\""+aisle+"\",\r\n"
				+ "    \"author\":\""+author+"\"\r\n"
				+ "}";
	}
	
	public static String getPayloadForDelete(String id)
	{
		return "{\r\n"
				+ "    \"ID\":\""+id+"\"\r\n"
				+ "}";
	}
	
	public static String resource_url(String type,String param)
	{
		if(type.equals("post"))
		{
			return "Library/Addbook.php";
		}
		else if(type.equals("get_auth"))
		{
			return "Library/GetBook.php?AuthorName="+param;
		}
		else if(type.equals("get_id"))
		{
			return "Library/GetBook.php?ID="+param;
		}
		else if(type.equals("delete"))
		{
			return "Library/DeleteBook.php";
		}
		
		return "";
		 
	}
	
	public String getId(String response)
	{
		JsonPath js = new JsonPath(response);
		
		return js.getString("ID");
	}
}
