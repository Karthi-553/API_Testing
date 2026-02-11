package main;

public class APi_Automation {

	public static void main(String[] args) {
		
		String bookName="Love1";
		String isbn="edge";
		String aisle="259";
		String author="Karthik";
		
		String payLoad = API_Operations.getPayload(bookName,isbn,aisle,author);
		String post_resource_url = API_Operations.resource_url("post","");
		
		String url  = "http://216.10.245.166";
		
		API_Operations opr = new API_Operations(url);
		
		//To Post a new book
		
		
		String response_after_post = opr.postMethod(payLoad, post_resource_url);
		String id_after_post = opr.getId(response_after_post);
		System.out.println("ID after response "+id_after_post);
		
		
		//To get book by using author name
		
		
		String get_resource_url = API_Operations.resource_url("get_auth","Karthik");
		String response_after_get_Authorname = opr.getBooksByAuthorName(author,get_resource_url);
		System.out.println(response_after_get_Authorname);
		
		//To get book by using id name
		
		//String get_resource_url_get = API_Operations.resource_url("get_id","3389");
		String get_resource_url_get = API_Operations.resource_url("get_id",id_after_post);
		String response_after_get_id = opr.getBooksById(author,get_resource_url_get);
		System.out.println(response_after_get_id);
		
		//Delete a book by using id
		
		String del_resource_url = API_Operations.resource_url("delete","");
		String response_after_delete = opr.deleteBook(API_Operations.getPayloadForDelete(id_after_post),del_resource_url);
		System.out.println(response_after_delete);
	}

}
