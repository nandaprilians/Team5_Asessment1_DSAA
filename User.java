/**
 * TUGAS KELOMPOK 1
 * Data Structures and Algorithm Analysis
 *
 * Anggota Kelompok:
 * 1. 2502036590 - Andrian Fauzi
 * 2. 2902760422 - Muhammad Thoriq Agil
 * 3. 2902764433 - Tengku Fazly Ibni Sony
 * 4. 2902794146 - Nanda Putri Aulia Aprilian
 * 5. 2902795924 - Kysha Alexandra
 */

public class User {

    // Enkapsulasi
    private String nama;
    private String username;

    // Constructor
    public User(String nama, String username) {
        this.nama = nama;
        this.username = username;
    }

    // Getter dan Setter
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // Method polymorphism
    public void tampilkanAkses() {
        System.out.println("Akses sebagai User.");
    }
}