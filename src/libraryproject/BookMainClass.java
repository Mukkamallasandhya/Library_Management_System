package libraryproject;
import java.util.Scanner;
public class BookMainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
Library l=new Library();
boolean status=true;
while(status)
{
	System.out.print(" choose choices \n 1.add book \n 2. show books \n 3.search book by id \n 4. search book by author \n 5.update book cost by title \n 6. remove book by title \n 7. exit");
	int n=sc.nextInt();
	switch(n)
	{
	case 1:
	{
		System.out.println("enter book title");
		String title=sc.next();
		System.out.println("enter book id");
		int bookId=sc.nextInt();
		System.out.println("enter book cost");
		int bookCost=sc.nextInt();
		System.out.println("enter book author");
		String bookAuthor=sc.next();
		System.out.println("enter no of pages");
		int noOfPages=sc.nextInt();
		l.addBook(new Book(title, bookCost, bookAuthor, bookId, noOfPages));
		System.out.println();
	}
	break;
	case 2:
	{
		System.out.println("show books");
		l.showBook();
	}
	break;
	case 3:
	{
		System.out.println("enter book id");
		int bookId=sc.nextInt();
		l.serachBookById(bookId);
	}
	break;
	case 4:
	{
		System.out.println("enter book author");
		String author=sc.next();
		l.serachBookByAuthor(author);
	}
	break;
	case 5:
	{
		System.out.println("update cost enetr updated cost");
		int bookCost=sc.nextInt();
		System.out.println("update cost enetr author");
		String bookAuthor=sc.next();
		l.bookUpdated(bookAuthor, bookCost);
	}
	break;
	case 6:
	{
		System.out.println("enter book id");
		int bookId=sc.nextInt();
		l.remove(bookId);
	}
	break;
	case 7:
	{
		status=false;
		System.out.println("thank you");
	}
	break;
	default :
	{
		System.out.println("exit");
	}
	}
}
}

}
