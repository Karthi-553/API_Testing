package files;

import io.restassured.path.json.JsonPath;

public class JsonToString {
	public static String rawToJson(String response, String id)
	{
		JsonPath js = new JsonPath(response);
		  String reqid = js.get(id).toString();
		  //String placeId = js.getString("place_id");
		  System.out.println("Place Id is "+reqid);
		  
		  return reqid;
	}
}
