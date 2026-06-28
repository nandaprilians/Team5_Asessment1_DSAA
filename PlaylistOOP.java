/**
 * =====================================================
 * Team Assignment 1
 * Data Structures and Algorithm Analysis
 *
 * Sistem Manajemen Playlist Musik
 *
 * Anggota Kelompok:
 * 1. 2502036590 - Andrian Fauzi
 * 2. 2902760422 - Muhammad Thoriq Agil
 * 3. 2902764433 - Tengku Fazly Ibni Sony
 * 4. 2902794146 - Nanda Putri Aulia Aprilian
 * 5. 2902795924 - Kysha Alexandra
 * =====================================================
 */

public class PlaylistOOP {

    public static void main(String[] args) {

        /**
         * Membuat objek Admin
         */
        Admin admin = new Admin(
                "Andrian Fauzi",
                "andrian_admin"
        );

        /**
         * Membuat objek Member
         */
        Member member = new Member(
                "Nanda Putri",
                "nanda_putri",
                admin
        );

        /**
         * Menampilkan hak akses user
         * (Polymorphism)
         */
        System.out.println(
                "===== INFORMASI PENGGUNA ====="
        );

        admin.tampilkanAkses();

        System.out.println();

        member.tampilkanAkses();

        /**
         * Admin menambahkan lagu
         */
        System.out.println(
                "\n===== ADMIN MENAMBAHKAN LAGU ====="
        );

        admin.tambahLagu(
                "Heavy Rotation",
                "JKT48",
                4.12
        );

        admin.tambahLagu(
                "Fortune Cookie Yang Mencinta",
                "JKT48",
                4.45
        );

        admin.tambahLagu(
                "Rapsodi",
                "JKT48",
                4.25
        );

        admin.tambahLagu(
                "Dirimu Melody",
                "JKT48",
                4.30
        );

        admin.tambahLagu(
                "River",
                "JKT48",
                4.05
        );

        /**
         * Admin melihat semua lagu
         */
        admin.lihatSemuaLagu();

        /**
         * Member melihat playlist
         */
        member.lihatDaftarLagu();

        /**
         * Member mencari lagu
         */
        member.cariLagu("Rapsodi");

        /**
         * Member menghitung rata-rata durasi
         */
        member.hitungRataRataDurasi();

        System.out.println(
                "\nProgram selesai dijalankan."
        );
    }
}