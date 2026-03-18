public class LoanRecord {

    private Resource resource;
    private Patron patron;

    public LoanRecord(Resource resource, Patron patron) {
        this.resource = resource;
        this.patron = patron;
    }

    public Resource getResource() {
        return resource;
    }

    public Patron getPatron() {
        return patron;
    }
}
