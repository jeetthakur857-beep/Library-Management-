package com.java;

import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

/* Create class for Book
 * Book ID
 * Book Name
 * Author Name
 * Book Genre
 * Book Price
 * 1. Add Book
 * 2. Delete Book
 * 3. Change Book Info
 * 4. Search Book
 * 5. All Books
 * 6. Exit 
 * IMP Custom exceptions for all of this*/

// This are the custom Exception

    class BookNotFoundException extends Exception{
    	public BookNotFoundException(String message) {
    		super(message);
    	}
    }
    class DuplicateBookException extends Exception{
    	public DuplicateBookException(String message) {
    		super(message);
    	}
    }
    class InvalidPriceException extends Exception{
    	public InvalidPriceException(String message) {
    		super(message);
    	}
    }
    
    
	 class Books{
		int BookID,BookPrice;
		String BookName,AuthorName,BookGenre;
	    static HashMap<Integer, Books> bookMap = new HashMap<>();
	    static Scanner sc = new Scanner(System.in);
	    public Books() {
	    }
	    
	    
	 public Books(int bookID, int bookPrice, String bookName, String authorName, String bookGenre) {
			super();
			BookID = bookID;
			BookPrice = bookPrice;
			BookName = bookName;
			AuthorName = authorName;
			BookGenre = bookGenre;
		}
	 
	 
	 // This function is for input the valid book details.
	  void inputDetails() throws DuplicateBookException, InvalidPriceException{
		 System.out.print("Enter Book ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();
	        if (bookMap.containsKey(id)) {
	            throw new DuplicateBookException(
	                    "Book ID already exists Please Enter new Book ID!");
	        }
	    
		System.out.println("Enter Book Name");
	    String name=sc.nextLine();
	    
		System.out.println("Enter Author Name");
		String authorname=sc.nextLine();
		
		System.out.println("Enter Book Genre");
		String genre=sc.nextLine();
		
		System.out.println("Enter Book Price");
		int price=sc.nextInt();
		
		if (price <= 0) {
            throw new InvalidPriceException(
                    "Book price must be greater than zero Please enter valid price!");
        }
		Books m = new Books(id, price, name, authorname, genre);
           bookMap.put(id, m);
                System.out.println("Book added successfully!");		
		}
	  
	 
	  // This function is for to delete the any book and its details.
	    void deleteBook() throws BookNotFoundException {
	        System.out.print("Enter Book ID: ");
	        BookID = sc.nextInt();
	        if (!bookMap.containsKey(BookID)) {
	            throw new BookNotFoundException(
	                    "Book not found!");
	        }
	        bookMap.remove(BookID);
	        System.out.println("Book deleted successfully!");
	    }
	    
	    
	    // This function is for to display the book details.
		void displayDetails() {
			System.out.println("---------- Book Details ----------");
			System.out.println("Book Id:- "+BookID);
			System.out.println("Book Name:- "+BookName);
			System.out.println("Author Name:- "+AuthorName);
			System.out.println("Book Genre:- "+BookGenre);
			System.out.println("Book Price:- "+BookPrice);
		}
		
		
		// This function is for to update any book details by entering the valid unique book ID.
		void updateBook() throws BookNotFoundException, InvalidPriceException {

	        System.out.print("Enter Book ID: ");
	        BookID = sc.nextInt();
	        sc.nextLine();

	        if (!bookMap.containsKey(BookID)) {
	            throw new BookNotFoundException(
	                    "Book not found!");
	        }
	        Books m= bookMap.get(BookID);
	        

	        System.out.print("Enter New Book Name: ");
	        m.BookName = sc.nextLine();

	        System.out.print("Enter New Author: ");
	        m.AuthorName = sc.nextLine();

	        System.out.print("Enter New Genre: ");
	        m.BookGenre = sc.nextLine();

	        System.out.print("Enter New Book Price: ");
	        m.BookPrice = sc.nextInt();

	        if (m.BookPrice <= 0) {
	            throw new InvalidPriceException(
	                    "Invalid Book price!");
	        }

	        System.out.println("Book Info updated successfully!");
	    }
		
		
		// This function is for to search any book by entering the valid unique book ID.
		void searchBook() throws BookNotFoundException {

	        System.out.print("Enter Book ID: ");
	        int id = sc.nextInt();

	        if (!bookMap.containsKey(id)) {
	            throw new BookNotFoundException(
	                    "Book not found!");
	        }

	        bookMap.get(id).displayDetails();
	    }
		
		
		// This function is for to display all the books details.
	    void displayBooks() throws BookNotFoundException{
	        if (bookMap.isEmpty()) {
	            System.out.println("No Books available!");
	            return;
	        }
	        for (Map.Entry<Integer, Books> entry :
	                bookMap.entrySet()) {
	            entry.getValue().displayDetails();
	        }
	    }
}

	
public class Library_Management {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int choice=0;
		
		Books b=new Books();
		
		do {
		System.out.println("---------- This Is A Library Management System For Books ----------");
		System.out.println("Press 1 for Add Book");
		System.out.println("Press 2 for Delete Book");
		System.out.println("Press 3 for Change Book Info");
		System.out.println("Press 4 for Search The Book");
		System.out.println("Press 5 for All Book Info");
		System.out.println("Press 6 for Exit");
		
		System.out.println("Enter Your Choice:-");
	    choice=sc.nextInt();
		
	    try{  
		switch (choice) {
		
		case 1:
			b.inputDetails();
			break;
			
		case 2:
			b.deleteBook();
			break;
			
		case 3:
			b.updateBook();
			break;
			
		case 4:
			b.searchBook();
			break;
			
		case 5:
			b.displayBooks();
			break;
			
		case 6:
			System.out.println("Thank You");
			break;
			
		default :
			System.out.println("Invalid Choice");
		}
		}catch (BookNotFoundException | DuplicateBookException | InvalidPriceException e) {
            System.out.println("Error: " + e.getMessage());
		}
		} while (choice !=6);
	sc.close();
	}
}

	 





