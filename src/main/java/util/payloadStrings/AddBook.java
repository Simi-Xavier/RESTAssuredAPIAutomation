package util.payloadStrings;

import util.JsonConversionToString;

public class AddBook{
	
	
	public String newBookDetails() throws Exception {
		
		String newBook = JsonConversionToString.getPayLoadToString("book1", "AddBook.json");
		return newBook;
		
	}
	
	public String addBook2() throws Exception {
		
		String addBook2 = JsonConversionToString.getPayLoadToString("book2", "AddBook.json");
		return addBook2;
		
	}
	
	
}