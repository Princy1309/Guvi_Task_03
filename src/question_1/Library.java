package question_1;

public class Library {

	private Book[] books;
	private int count;
	
	public Library() {
		books=new Book[5];
		count = 0;
	}
	
	// TO add Books
	public void addBooks(Book book) {
		if(count<books.length) {
			books[count]=book;
			count++;
		}
		else {
			System.out.println("Library is full");
		}
	}
	
	// To Remove books
	public void removeBook(int bookId) {
		for(int i=0;i<books.length;i++) {
			if(books[i].getBookId() == bookId) {
				books[i]=books[count-1];
				books[count-1]=null;
				count--;
				System.out.println("Book removed ");
			}
		}
	}
	
	//To search Books
	public Book searchBook (int bookId) {
		for(int i=0;i<count;i++) {
			if(books[i].getBookId()== bookId) {
				return books[i];
			}
		}
		return null;
		
	}
	
	// To display books
	public void displayBooks() {
		for(int i=0;i<count;i++) {
			System.out.println("ID: " + books[i].getBookId() + ", Title: " + books[i].getTitle()
                    + ", Author: " + books[i].getAuthor() + ", Available: " + books[i].getisAvailable());
		}
		
	}
	
}
