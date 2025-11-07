public class Ausleihe {
    private int id;
    private int personId;
    private int kleidungsId;
    private String datum;

    public Ausleihe(int personId, int kleidungsId, String datum) {
        this.personId = personId;
        this.kleidungsId = kleidungsId;
        this.datum = datum;
    }

    public Ausleihe(int id, int personId, int kleidungsId, String datum) {
        this.id = id;
        this.personId = personId;
        this.kleidungsId = kleidungsId;
        this.datum = datum;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getPersonId() { return personId; }
    public int getKleidungsId() { return kleidungsId; }
    public String getDatum() { return datum; }

    @Override
    public String toString() {
        return "Ausleihe " + id + ": Person " + personId + " -> Kleidung " + kleidungsId + " am " + datum;
    }
}
