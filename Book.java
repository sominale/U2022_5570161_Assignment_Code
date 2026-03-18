public class Book extends Resource implements Borrowable {
    private String author;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public void borrowItem() {
        System.out.println("Book borrowed successfully");
    }

    public void returnItem() {
        System.out.println("Book returned");
    }
}
