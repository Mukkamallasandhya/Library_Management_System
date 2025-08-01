package libraryproject;

import java.io.Serializable;

public class Book implements Serializable{

	private String bookTittle;
	private int bookCost;
	private String bookAuthor;
	private int bookId;
	private int noOfPages;
	public Book() {}
	public Book(String bookTittle, int bookCost, String bookAuthor, int bookId, int noOfPages) {
	
		this.bookTittle = bookTittle;
		this.bookCost = bookCost;
		this.bookAuthor = bookAuthor;
		this.bookId = bookId;
		this.noOfPages = noOfPages;
	}
	public String getBookTittle() {
		return bookTittle;
	}
	public void setBookTittle(String bookTittle) {
		this.bookTittle = bookTittle;
	}
	public int getBookCost() {
		return bookCost;
	}
	public void setBookCost(int bookCost) {
		this.bookCost = bookCost;
	}
	public int getNoOfPages() {
		return noOfPages;
	}
	public void setNoOfPages(int noOfPages) {
		this.noOfPages = noOfPages;
	}
	public String getBookAuthor() {
		return bookAuthor;
	}
	public int getBookId() {
		return bookId;
	}
	
	public void display()
	{
		System.out.println("book title"+getBookTittle());
		System.out.println("book id"+getBookId());
		System.out.println("book author"+getBookAuthor());
		System.out.println("book cost"+getBookCost());
		System.out.println("book no of pages"+getNoOfPages());
	}
	@Override
	public String toString()
{
		return "book title "+getBookTittle()+" \n book author"+getBookAuthor()+"\n book cost"+getBookCost()+"\n book id"+getBookId()+"\n book np of pages"+getNoOfPages();
		}
}
