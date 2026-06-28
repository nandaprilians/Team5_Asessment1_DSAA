/**
 * Class Admin
 * Child class dari User
 */

public class Admin extends User {

    private Lagu[] playlist;
    private int jumlahLagu;

    private static final int MAX_LAGU = 100;

    // Constructor
    public Admin(String nama, String username) {
        super(nama, username);
        playlist = new Lagu[MAX_LAGU];
        jumlahLagu = 0;
    }

    /**
     * Polymorphism
     */
    @Override
    public void tampilkanAkses() {
        System.out.println("Admin : " + getNama()
                + " (@" + getUsername() + ")");
        System.out.println("Akses : Menambahkan dan mengelola lagu.");
    }

    /**
     * Menambahkan lagu ke playlist
     */
    public void tambahLagu(String judul, String artis, double durasi) {

        if (jumlahLagu < MAX_LAGU) {

            playlist[jumlahLagu] =
                    new Lagu(judul, artis, durasi);

            jumlahLagu++;

            System.out.println(
                    "Lagu \"" + judul + "\" berhasil ditambahkan."
            );
        } else {
            System.out.println("Playlist penuh.");
        }
    }

    /**
     * Menampilkan seluruh lagu
     */
    public void lihatSemuaLagu() {

        System.out.println("\n===== DAFTAR LAGU ADMIN =====");

        if (jumlahLagu == 0) {
            System.out.println("Belum ada lagu.");
            return;
        }

        for (int i = 0; i < jumlahLagu; i++) {

            System.out.println("Lagu #" + (i + 1));

            playlist[i].tampilkanInfo();
        }
    }

    // Getter untuk Member
    public Lagu[] getPlaylist() {
        return playlist;
    }

    public int getJumlahLagu() {
        return jumlahLagu;
    }
}