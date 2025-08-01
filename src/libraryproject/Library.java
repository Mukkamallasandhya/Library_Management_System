package libraryproject;

import java.util.ArrayList;
import java.util.Iterator;

public class Library {
private Book b;
private ArrayList<Book> book=new ArrayList<Book>();

public void addBook(Book b)
{
	book.add(b);
	System.out.print("book is added succesfully");
	
}
public void showBook()
{
	boolean isShowBook=false;
	if(book.isEmpty())
	{
		System.out.println("book is not added yet.....");
	}
	else
	{
		for(Book b:book)
		{
			System.out.println("book are "+b);
			isShowBook=true;
		}
	}
	if(isShowBook=false)
	{
		System.out.println("book are not added yet.....");
	}
}

public void serachBookById(int bookId)
{
	boolean isFound=false;
	if(book.isEmpty())
	{
		System.out.println("book are not added yet.....");
	}
	else
	{
		for(Book b:book)
		{
			if(b.getBookId()==bookId)
			{
				System.out.println(b.getBookTittle()+" book is found");
				isFound=true;
			}
		}
	}
	if(isFound==false)
	{
		System.out.println("book is not found ,,, invalid id ,,, book is not added yet......");
	}
}

public void serachBookByAuthor(String bookAuthor)
{
	boolean isFound=false;
	if(book.isEmpty())
	{
		System.out.println("book are not added yet.....");
	}
	else
	{
		for(Book b:book)
		{
			if(b.getBookAuthor().equalsIgnoreCase(bookAuthor))
			{
				System.out.println(b.getBookTittle()+" book is written by"+b.getBookAuthor());
				isFound=true;
			}
		}
	}
	if(isFound==false)
	{
		System.out.println("book is not found ,,, invalid id ,,, book is not added yet......");
	}
}

public void bookUpdated(String bookAuthor,int newCost)
{
	boolean isFound=false;
	if(book.isEmpty())
	{
		System.out.println("book is not added yet.....");
	}
	else
	{
		for(Book b:book)
		{
			if(b.getBookAuthor().equalsIgnoreCase(bookAuthor))
			{
				b.setBookCost(newCost);
			}
				System.out.println("book cost"+b.getBookCost());
				isFound=true;
		}
	}
	if(isFound==false)
	{
		System.out.println("book cost is not updated");
	}
	
}
public void  remove(int bookId)
{
	boolean isFound=false;
	if(book.isEmpty())
	{
		System.out.println("book is not added yet.....");
	}
	else
	{
	Iterator <Book> books=book.iterator();
	while(books.hasNext())
	{
	 Book b=books.next();
	 {
		 if(b.getBookId()==bookId)
		 {
			 books.remove();
			 System.out.println("book is removed");
			 isFound=true;
		 }
	 }
	}
	}
	if(isFound==false)
	{
		System.out.println("book id is invalid for removing");
	}
}

}
