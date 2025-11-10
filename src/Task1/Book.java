package Task1;

public class Book {
    private String title; //
    private String author;
    private int year;
    private  boolean isAvailable; // We choose a boolean here because the two states are (available or borrowed)

    private static int totalBooks;


    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isAvailable = true; // Default variable for status
        totalBooks++; // This increments the value of the books

    }
    // This wasn't asked but I added also getter methods

    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public int getYear() {
        return year;
    }
    public boolean isAvailable() {
        return isAvailable;
    }

    public void borrowBook(){
        this.isAvailable = false;
    }
    public void returnBook(){
        this.isAvailable = true;
    }

    public static int getTotalBooks(){
        return totalBooks;
    }

    // toString method
    @Override
    public String toString() {
        return title + " by " + author + " released in the year  " + year + " and is currently: " + isAvailable;
    }
}
