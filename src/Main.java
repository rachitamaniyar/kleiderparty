import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        DBHelper db = new DBHelper();
        db.openConnection("jdbc:sqlite:C:\\Users\\rachi\\OneDrive - FH CAMPUS 02\\SWENG\\semester 2\\dbp_2\\kleiderparty.db");

        // -- Tabellen erstellen
        db.createTablePerson();
        db.createTableKleiderschrank();
        db.createTableAusleihliste();

        // -- Personen einfügen
        Person anna = new Person("Anna", "Freundin");
        Person max = new Person("Max", "Kollege");
        Person lisa = new Person("Lisa", "Familie");
        db.insertPerson(anna);
        db.insertPerson(max);
        db.insertPerson(lisa);

        // -- Kleidung hinzufügen
        Kleidung hose = new Kleidung("Hose", "M", "Blau");
        Kleidung hut = new Kleidung("Hut", "L", "Schwarz");
        Kleidung kleid = new Kleidung("Kleid", "S", "Rot");
        Kleidung handschuhe = new Kleidung("Handschuhe", "M", "Weiß");
        db.insertKleidung(hose);
        db.insertKleidung(hut);
        db.insertKleidung(kleid);
        db.insertKleidung(handschuhe);

        // -- Ausleihliste: Jede Person darf 3 Stücke ausleihen
        db.insertAusleihe(new Ausleihe(anna.getId(), hose.getId(), "2025-11-07"));
        db.insertAusleihe(new Ausleihe(anna.getId(), kleid.getId(), "2025-11-07"));
        db.insertAusleihe(new Ausleihe(anna.getId(), hut.getId(), "2025-11-07"));

        db.insertAusleihe(new Ausleihe(max.getId(), handschuhe.getId(), "2025-11-07"));

        // -- Ausgabe aller Personen
        System.out.println("\n--- Personen ---");
        for (Person p : db.getAllPersonen()) {
            System.out.println(p);
        }

        // -- Ausgabe aller Kleidungsstücke
        System.out.println("\n--- Kleiderschrank ---");
        for (Kleidung k : db.getAllKleidung()) {
            System.out.println(k);
        }

        // -- Ausgabe aller Ausleihen
        System.out.println("\n--- Ausleihliste ---");
        for (Ausleihe a : db.getAllAusleihen()) {
            System.out.println(a);
        }

        db.closeConnection();
    }
}
