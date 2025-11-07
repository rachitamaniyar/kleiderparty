public class Person {
    private int id;
    private String name;
    private String typ;

    public Person(String name, String typ) {
        this.name = name;
        this.typ = typ;
    }

    public Person(int id, String name, String typ) {
        this.id = id;
        this.name = name;
        this.typ = typ;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public String getTyp() { return typ; }

    @Override
    public String toString() {
        return id + ": " + name + " (" + typ + ")";
    }
}
