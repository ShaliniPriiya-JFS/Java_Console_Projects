package new_package;

public class LibraryBook {
	int bookId;
	String bookTitle;
	String authorName;
	int availableCopies;
	static String libraryName;
	static String librarianName;
	
	void displayBookdetails() {
		System.out.println("book id: "+bookId);
		System.out.println("bookTitle: "+bookTitle);
		System.out.println("authorName:  "+authorName);
		System.out.println("availablecopies: "+availableCopies);
		issueBookdetails();
		
	}
	void issueBookdetails(){
		availableCopies--;
		System.out.println("Book issued "+availableCopies);
		System.out.println("**********************************");
		
	}
	static{
		System.out.println("Library name: XYZ library ");
		System.out.println("Librarian name: Srikanth");
		System.out.println("**********************************");
	}
	
	public static void main(String[] args) {
		LibraryBook b1 = new LibraryBook();
		b1.bookId = 100;
		b1.bookTitle = "The doraemon world";
		b1.authorName = "Wault Disney";
		b1.availableCopies = 2;
		b1.displayBookdetails();
		
		
		LibraryBook b2 = new LibraryBook();
		b2.bookId = 101;
		b2.bookTitle = "The Cactus Story";
		b2.authorName = "Wault Disney";
		b2.availableCopies = 3;
		b2.displayBookdetails();
		
		

	}

}
