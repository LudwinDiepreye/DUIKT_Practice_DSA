package Task1;

public class Main {
    public static void main(String[] args) {
        // Let's create some books
        Book b1 = new Book("Head First Java","Kathy Sierra", 2003);
        Book b2 = new Book("Learning Python","Mark Lutz", 1996 );

        // Let's create some users to use the borrow the books
        User u1 = new User("Jack");
        User u2 = new User("Alice");

        //We also create a Librarian to register their taken books =
        Librarian librarian = new Librarian();

        u1.borrowBook(b1);
        // Since we inputted everything correctly, this should say that it was successful
        librarian.registerAction(u1,b1,"borrowed");

        u2.borrowBook(b1); //This should now fail as the book is not available anymore
        u2.borrowBook(b2);
        librarian.registerAction(u2,b2,"borrowed");

        //Returning a book
        u1.returnBook(b1);
        librarian.registerAction(u1,b1,"returned");

        System.out.println("\nTotal Books in Library: " + Library.getTotalBooks());

        //Gives us all the information available about the books
        System.out.println(b1);
        System.out.println(b2);
    }
}
