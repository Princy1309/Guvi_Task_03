package question_1;

public class Book {

	// Attributes
		private int bookId;
		private String title;
		private String author;
		private boolean isAvailable;

		//Constructor to initialize book attributes
		
		public Book(int bookId,String title,String author,boolean isAvailable) {
			
			this.bookId=bookId;
			this.title=title;
			this.author=author;
			this.isAvailable=isAvailable;
			
		}
		
		//Getter and Setter methods for book attributes
		
		public int getBookId() {return bookId;}
		public String getTitle() {return title;}
		public String getAuthor() {return author;}
		public boolean getisAvailable() {return isAvailable;}
		
		
		public void setBookId(int bookId) {
			this.bookId=bookId;
		}
		
		public void setTile(String title) {
			this.title=title;
		}
		public void setAuthor(String author) {
			this.author=author;
		}
		public void setBookId(boolean isAvailable) {
			this.isAvailable=isAvailable;
		}
		
		
}
