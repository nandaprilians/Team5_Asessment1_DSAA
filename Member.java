/**
 * Class Member
 * Child class dari User.
 */

public class Member extends User {

    private Admin admin;

    // Constructor
    public Member(String nama,
                  String username,
                  Admin admin) {

        super(nama, username);

        this.admin = admin;
    }

    /**
     * Polymorphism
     */
    @Override
    public void tampilkanAkses() {

        System.out.println("Member : "
                + getNama()
                + " (@"
                + getUsername()
                + ")");

        System.out.println(
                "Akses : Melihat daftar lagu, mencari lagu, dan menghitung rata-rata durasi."
        );
    }

    /**
     * Menampilkan seluruh lagu dalam playlist
     */
    public void lihatDaftarLagu() {

        System.out.println("\n===== DAFTAR LAGU MEMBER =====");

        int total = admin.getJumlahLagu();

        if (total == 0) {
            System.out.println("Belum ada lagu.");
            return;
        }

        Lagu[] playlist = admin.getPlaylist();

        for (int i = 0; i < total; i++) {

            System.out.println("Lagu #" + (i + 1));

            playlist[i].tampilkanInfo();
        }
    }

    /**
     * Mencari lagu berdasarkan judul
     */
    public void cariLagu(String keyword) {

        System.out.println(
                "\n===== HASIL PENCARIAN ====="
        );

        boolean ditemukan = false;

        Lagu[] playlist = admin.getPlaylist();

        int total = admin.getJumlahLagu();

        for (int i = 0; i < total; i++) {

            if (playlist[i].getJudul()
                    .toLowerCase()
                    .contains(keyword.toLowerCase())) {

                playlist[i].tampilkanInfo();

                ditemukan = true;
            }
        }

        if (!ditemukan) {

            System.out.println(
                    "Lagu tidak ditemukan."
            );
        }
    }

    /**
     * Menghitung rata-rata durasi lagu
     */
    public void hitungRataRataDurasi() {

        int total = admin.getJumlahLagu();

        if (total == 0) {

            System.out.println(
                    "Playlist kosong."
            );

            return;
        }

        Lagu[] playlist = admin.getPlaylist();

        double totalDurasi = 0;

        for (int i = 0; i < total; i++) {

            totalDurasi +=
                    playlist[i].getDurasi();
        }

        double rataRata =
                totalDurasi / total;

        System.out.println(
                "\n===== RATA-RATA DURASI ====="
        );

        System.out.printf(
                "Rata-rata durasi lagu : %.2f menit%n",
                rataRata
        );
    }
}