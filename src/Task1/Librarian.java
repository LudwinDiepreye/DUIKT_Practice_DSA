package Task1;

public class Librarian {
    //Register Action with method Overloading

    public void registerAction(User user, Book book, String action){
        System.out.println("Librarian registered: " + user.getName() + " " + action + " " + book.getTitle());
    }
}
