import java.sql.*;
import java.util.*;

public class DBHelper {
    private Connection conn;

    public void openConnection(String url) {
        try {
            conn = DriverManager.getConnection(url);
            System.out.println("Verbindung zur Datenbank hergestellt.");
        } catch (SQLException e) {
            System.out.println("Fehler beim Öffnen der Verbindung: " + e.getMessage());
        }
    }

    public void closeConnection() {
        try {
            if (conn != null) conn.close();
            System.out.println("Verbindung geschlossen.");
        } catch (SQLException e) {
            System.out.println("Fehler beim Schließen der Verbindung: " + e.getMessage());
        }
    }

    // --- Tabellen erstellen ---
    public void createTablePerson() {
        String sql = """
            CREATE TABLE IF NOT EXISTS Personen (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                typ TEXT NOT NULL
            );
        """;
        executeUpdate(sql);
    }

    public void createTableKleiderschrank() {
        String sql = """
            CREATE TABLE IF NOT EXISTS Kleiderschrank (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                kleidungsstueck_name TEXT NOT NULL,
                groesse TEXT,
                farbe TEXT
            );
        """;
        executeUpdate(sql);
    }

    public void createTableAusleihliste() {
        String sql = """
            CREATE TABLE IF NOT EXISTS Ausleihliste (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                person_id INTEGER NOT NULL,
                kleidungs_id INTEGER NOT NULL,
                datum TEXT NOT NULL,
                FOREIGN KEY(person_id) REFERENCES Personen(id),
                FOREIGN KEY(kleidungs_id) REFERENCES Kleiderschrank(id)
            );
        """;
        executeUpdate(sql);
    }

    // --- Insert Methoden ---
    public void insertPerson(Person p) {
        String sql = "INSERT INTO Personen(name, typ) VALUES(?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, p.getName());
            pstmt.setString(2, p.getTyp());
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) p.setId(rs.getInt(1));
        } catch (SQLException e) {
            System.out.println("Fehler beim Einfügen von Person: " + e.getMessage());
        }
    }

    public void insertKleidung(Kleidung k) {
        String sql = "INSERT INTO Kleiderschrank(kleidungsstueck_name, groesse, farbe) VALUES(?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, k.getName());
            pstmt.setString(2, k.getGroesse());
            pstmt.setString(3, k.getFarbe());
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) k.setId(rs.getInt(1));
        } catch (SQLException e) {
            System.out.println("Fehler beim Einfügen von Kleidung: " + e.getMessage());
        }
    }

    public void insertAusleihe(Ausleihe a) {
        int count = countBorrowedItems(a.getPersonId());
        if (count >= 3) {
            System.out.println(" Person mit ID " + a.getPersonId() + " hat bereits 3 Kleidungsstücke ausgeliehen!");
            return;
        }

        String sql = "INSERT INTO Ausleihliste(person_id, kleidungs_id, datum) VALUES(?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, a.getPersonId());
            pstmt.setInt(2, a.getKleidungsId());
            pstmt.setString(3, a.getDatum());
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) a.setId(rs.getInt(1));
            System.out.println("Ausleihe hinzugefügt für Person-ID " + a.getPersonId());
        } catch (SQLException e) {
            System.out.println("Fehler beim Einfügen in Ausleihliste: " + e.getMessage());
        }
    }


    // --- Select Methoden ---
    public List<Person> getAllPersonen() {
        List<Person> list = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Personen")) {
            while (rs.next()) {
                list.add(new Person(rs.getInt("id"), rs.getString("name"), rs.getString("typ")));
            }
        } catch (SQLException e) {
            System.out.println("Fehler beim Abrufen der Personen: " + e.getMessage());
        }
        return list;
    }

    public List<Kleidung> getAllKleidung() {
        List<Kleidung> list = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Kleiderschrank")) {
            while (rs.next()) {
                list.add(new Kleidung(rs.getInt("id"),
                        rs.getString("kleidungsstueck_name"),
                        rs.getString("groesse"),
                        rs.getString("farbe")));
            }
        } catch (SQLException e) {
            System.out.println("Fehler beim Abrufen der Kleidung: " + e.getMessage());
        }
        return list;
    }
    public int countBorrowedItems(int personId) {
        String sql = "SELECT COUNT(*) AS cnt FROM Ausleihliste WHERE person_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, personId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getInt("cnt");
        } catch (SQLException e) {
            System.out.println("Fehler beim Zählen der ausgeliehenen Kleidung: " + e.getMessage());
        }
        return 0;
    }

    public List<Ausleihe> getAllAusleihen() {
        List<Ausleihe> list = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Ausleihliste")) {
            while (rs.next()) {
                list.add(new Ausleihe(rs.getInt("id"),
                        rs.getInt("person_id"),
                        rs.getInt("kleidungs_id"),
                        rs.getString("datum")));
            }
        } catch (SQLException e) {
            System.out.println("Fehler beim Abrufen der Ausleihliste: " + e.getMessage());
        }
        return list;
    }

    private void executeUpdate(String sql) {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("SQL-Fehler: " + e.getMessage());
        }
    }
}

