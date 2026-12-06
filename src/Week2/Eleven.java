package Week2;

interface Readable {
    void read();
}

interface Writable {
    void write();
}

class Book implements Readable, Writable {
    public void read() {
        System.out.println("Book is being read");
    }

    public void write() {
        System.out.println("Book is being written");
    }
}

public class Eleven {
    public static void main(String[] args) {
        Book b = new Book();
        b.read();
        b.write();
    }
}