public class Kleidung {
    private int id;
    private String name;
    private String groesse;
    private String farbe;

    public Kleidung(String name, String groesse, String farbe) {
        this.name = name;
        this.groesse = groesse;
        this.farbe = farbe;
    }

    public Kleidung(int id, String name, String groesse, String farbe) {
        this.id = id;
        this.name = name;
        this.groesse = groesse;
        this.farbe = farbe;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public String getGroesse() { return groesse; }
    public String getFarbe() { return farbe; }

    @Override
    public String toString() {
        return id + ": " + name + " (" + groesse + ", " + farbe + ")";
    }
}
