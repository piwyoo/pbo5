import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("  SIMULASI PROGRAM ENCAPSULATION - PBO  ");
        System.out.println("=========================================\n");

        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // buang newline
            System.out.println();

            switch (pilihan) {
                case 1 -> simulasiMahasiswa();
                case 2 -> simulasiDosen();
                case 3 -> simulasiLengkap();
                case 0 -> System.out.println("Terima kasih! Program selesai.");
                default -> System.out.println("Pilihan tidak valid, coba lagi.\n");
            }
        } while (pilihan != 0);

        scanner.close();
    }

    // ─────────────────────────────────────────
    //  MENU UTAMA
    // ─────────────────────────────────────────
    static void tampilkanMenu() {
        System.out.println("------ MENU UTAMA ------");
        System.out.println("1. Simulasi Mahasiswa");
        System.out.println("2. Simulasi Dosen");
        System.out.println("3. Simulasi Lengkap (Mahasiswa + Dosen)");
        System.out.println("0. Keluar");
        System.out.println("------------------------");
    }

    // ─────────────────────────────────────────
    //  SIMULASI MAHASISWA
    // ─────────────────────────────────────────
    static void simulasiMahasiswa() {
        System.out.println("=== INPUT DATA MAHASISWA ===");
        System.out.print("Nama Mahasiswa : ");
        String nama = scanner.nextLine();
        System.out.print("Alamat         : ");
        String alamat = scanner.nextLine();

        Student mhs = new Student(nama, alamat);

        System.out.println("\nData mahasiswa berhasil dibuat:");
        System.out.println(mhs);

        // Tambah mata kuliah & nilai
        System.out.print("\nBerapa mata kuliah yang ingin ditambahkan? ");
        int jmlMatkul = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < jmlMatkul; i++) {
            System.out.println("\n[Mata Kuliah " + (i + 1) + "]");
            System.out.print("Nama Mata Kuliah : ");
            String matkul = scanner.nextLine();
            System.out.print("Nilai            : ");
            int nilai = scanner.nextInt();
            scanner.nextLine();
            mhs.addCourseGrade(matkul, nilai);
        }

        // Tampilkan hasil
        System.out.println();
        mhs.printGrades();
        System.out.printf("Rata-rata Nilai  : %.2f%n%n", mhs.getAverageGrade());

        // Uji setAddress
        System.out.print("Update alamat mahasiswa (kosongkan jika tidak): ");
        String alamatBaru = scanner.nextLine();
        if (!alamatBaru.isBlank()) {
            mhs.setAddress(alamatBaru);
            System.out.println("Alamat diperbarui. Data terbaru: " + mhs);
        }
        System.out.println();
    }

    // ─────────────────────────────────────────
    //  SIMULASI DOSEN
    // ─────────────────────────────────────────
    static void simulasiDosen() {
        System.out.println("=== INPUT DATA DOSEN ===");
        System.out.print("Nama Dosen : ");
        String nama = scanner.nextLine();
        System.out.print("Alamat     : ");
        String alamat = scanner.nextLine();

        Teacher dosen = new Teacher(nama, alamat);
        System.out.println("\nData dosen berhasil dibuat:");
        System.out.println(dosen.tpString());

        // Tambah mata kuliah
        System.out.print("\nBerapa mata kuliah yang diampu? ");
        int jmlMatkul = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < jmlMatkul; i++) {
            System.out.print("Nama Mata Kuliah " + (i + 1) + ": ");
            String matkul = scanner.nextLine();
            dosen.addCourse(matkul);
        }

        System.out.println("\nData dosen setelah penambahan:");
        System.out.println(dosen);

        // Uji removeCourse
        System.out.print("\nMata kuliah yang ingin dihapus (kosongkan jika tidak ada): ");
        String hapus = scanner.nextLine();
        if (!hapus.isBlank()) {
            dosen.removeCourse(hapus);
        }

        // Uji addCourse duplikat
        System.out.print("Coba tambah mata kuliah lagi (uji duplikat): ");
        String duplikat = scanner.nextLine();
        if (!duplikat.isBlank()) {
            dosen.addCourse(duplikat);
        }

        System.out.println("\nData dosen final:");
        System.out.println(dosen);
        System.out.println();
    }

    // ─────────────────────────────────────────
    //  SIMULASI LENGKAP
    // ─────────────────────────────────────────
    static void simulasiLengkap() {
        System.out.println("========================================");
        System.out.println("  SIMULASI LENGKAP — MAHASISWA & DOSEN  ");
        System.out.println("========================================\n");

        // ── Buat dosen ──
        System.out.println("--- INPUT DATA DOSEN ---");
        System.out.print("Nama Dosen  : ");
        String namaDosen = scanner.nextLine();
        System.out.print("Alamat      : ");
        String alamatDosen = scanner.nextLine();
        Teacher dosen = new Teacher(namaDosen, alamatDosen);

        dosen.addCourse("Pemrograman Berorientasi Objek");
        dosen.addCourse("Algoritma dan Struktur Data");
        dosen.addCourse("Basis Data");

        System.out.println("\n" + dosen);

        // ── Buat mahasiswa ──
        System.out.println("--- INPUT DATA MAHASISWA ---");
        System.out.print("Nama Mahasiswa : ");
        String namaMhs = scanner.nextLine();
        System.out.print("Alamat         : ");
        String alamatMhs = scanner.nextLine();
        Student mhs = new Student(namaMhs, alamatMhs);

        mhs.addCourseGrade("Pemrograman Berorientasi Objek", 90);
        mhs.addCourseGrade("Algoritma dan Struktur Data", 85);
        mhs.addCourseGrade("Basis Data", 88);

        System.out.println("\n" + mhs);
        System.out.println();
        mhs.printGrades();
        System.out.printf("Rata-rata Nilai : %.2f%n%n", mhs.getAverageGrade());

        // ── Uji fitur lain ──
        System.out.println("--- UJI FITUR TAMBAHAN ---");
        System.out.println("getName() dosen  : " + dosen.getName());
        System.out.println("getAddress() mhs : " + mhs.getAddress());

        // Update alamat mahasiswa
        mhs.setAddress("Jl. Merdeka No. 99, Jakarta");
        System.out.println("Setelah setAddress → " + mhs);

        // Uji removeCourse dosen — hapus yang tidak ada
        System.out.println("\nMencoba hapus 'Kalkulus' (tidak ada):");
        dosen.removeCourse("Kalkulus");

        // Uji addCourse duplikat
        System.out.println("\nMencoba tambah 'Basis Data' lagi (duplikat):");
        dosen.addCourse("Basis Data");

        System.out.println("\nData dosen final:");
        System.out.println(dosen);
        System.out.println();
    }
}
