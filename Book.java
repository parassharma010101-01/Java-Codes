class Book {
    int bookId;
    String bookName;
    String author;

    void input(int id, String name, String a) {
        bookId = id;
        bookName = name;
        author = a;
    }

    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
    }

    public static void main(String[] args) {
        Book b = new Book();

        b.input(1, "Java Basics", "James");

        b.display();
    }
}