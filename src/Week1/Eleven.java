package Week1;

public class Eleven {
    private String title;
    private String author;
    private int year;

    public Eleven(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author + ", Year: " + year;
    }

    public static void main(String[] args) {
        Eleven book = new Eleven("Harry Potter", "J.K. Rowling", 1997);
        System.out.println(book);
    }
}