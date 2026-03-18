public class Library {

    public void searchResource(String title) {
        System.out.println("Searching resource by title: " + title);
    }

    public void searchResource(String author, int year) {
        System.out.println("Searching resource by author and year: " + author + " " + year);
    }
}
