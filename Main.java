public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        Book book = new Book("Java Programming", "Smith", 2023);

        library.searchResource("Java Programming");
        library.searchResource("Smith", 2023);

        System.out.println("Book loan duration: " + book.getLoanDuration());

        DigitalMedia media = new DigitalMedia();

        System.out.println("Digital media loan duration: " + media.getLoanDuration());
    }
}
