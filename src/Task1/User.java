package Task1;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private List<Book> borrowedBooks;


    public User(String name){
        this.name = name;
        this.borrowedBooks = new ArrayList<Book>(); // creates a new ArrayList of this user of the books that he has borrowed
    }

    public String getName(){
        return name;
    }

    public List<Book> getBorrowedBooks(){
        return borrowedBooks;
    }

    public void borrowBook(Book book){

        if(book.isAvailable()){ // If the book is available, do this
            book.borrowBook(); // borrow book
            System.out.println(name + " borrowed " + book.getTitle()); // Print out a message that this user borrowed this book
        } else {
            System.out.println("Sorry, " + book.getTitle() + " is not available" );
        }
    }

    public void returnBook(Book book){
        if(!book.isAvailable()){
            book.returnBook();
            System.out.println(name + " returned " + book.getTitle());
        }else{
            System.out.println(book.getTitle() + " was not borrowed" );
        }
    }

    @Override
    public String toString(){
        return "User; " + name + " borrowed books: " + borrowedBooks.size();
    }
}
