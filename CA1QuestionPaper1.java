class Book{
	private int bookId;
	private String title;
	private String author;

	public void setBook(int bookId, String title, String author){
		this.bookId = bookId;
		this.title = title;
		this.author = author;
	}
	public int getBookId(){ return bookId; }
	public String getTitle(){ return title; }
	public String getAuthor(){ return author; }
}
	
class BookUtility{
	public static void displayBook(Book b){
		System.out.println(b.getBookId());
		System.out.println(b.getTitle());
		System.out.println(b.getAuthor());
	}
}

class CA1QuestionPaper1{
	public static void main(String[] args){
		Book book1 = new Book();
		Book book2 = new Book();

		book1.setBook(001, "Python", "Satheesh Sir");
		
		BookUtility.displayBook(book1);
	}
}
