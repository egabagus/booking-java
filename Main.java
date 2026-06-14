import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;
import java.io.*;

/**
 * ============================================================
 *   Aplikasi Restoran - Tugas Praktik 3 (OOP)
 * ============================================================
 *  Konsep OOP yang diterapkan:
 *   - ABSTRACTION   : MenuItem (abstract class) + method abstrak tampilMenu()
 *   - INHERITANCE   : Makanan, Minuman, Diskon extends MenuItem
 *   - POLYMORPHISM  : tampilMenu() berbeda di tiap subclass,
 *                      dipanggil secara seragam lewat referensi MenuItem
 *   - ENCAPSULATION : seluruh atribut bersifat private + getter/setter
 *   - EXCEPTION     : MenuTidakDitemukanException untuk akses item
 *                      yang tidak ada di daftar menu
 *   - FILE I/O      : simpan / muat menu.txt dan struk.txt
 *   - ArrayList     : Menu & Pesanan menyimpan data dalam ArrayList
 *
 *  File data:
 *   - menu.txt  : daftar menu (dimuat saat start, disimpan saat keluar
 *                  atau lewat menu "Simpan Menu")
 *   - struk.txt : riwayat struk pesanan (di-append setiap transaksi)
 * ============================================================
 */
public class Main {

    static Scanner sc = new Scanner(System.in);
    static Menu menu = new Menu();

    static final String FILE_MENU  = "menu.txt";
    static final String FILE_STRUK = "struk.txt";

    // ================================================================
    //  MAIN  -  Titik masuk program
    // ================================================================
    public static void main(String[] args) {
        muatMenuAwal();

        boolean berjalan = true;
        while (berjalan) {
            tampilMenuUtama();
            int pilihan = bacaInt("Pilihan Anda : ");

            switch (pilihan) {
                case 1:
                    System.out.println();
                    menu.tampilkanMenu();
                    break;
                case 2:
                    tambahItemMenu();
                    break;
                case 3:
                    buatPesanan();
                    break;
                case 4:
                    lihatRiwayatStruk();
                    break;
                case 5:
                    simpanMenu();
                    break;
                case 6:
                    muatMenuDariFile();
                    break;
                case 7:
                    berjalan = false;
                    break;
                default:
                    System.out.println("[!] Pilihan tidak valid. Masukkan angka 1-7.");
            }
        }

        // Simpan menu secara otomatis sebelum keluar
        try {
            menu.simpanKeFile(FILE_MENU);
            System.out.println("[INFO] Menu otomatis disimpan ke " + FILE_MENU);
        } catch (IOException e) {
            System.out.println("[!] Gagal menyimpan menu: " + e.getMessage());
        }

        System.out.println("\nTerima kasih telah menggunakan aplikasi ini. Sampai jumpa!");
        sc.close();
    }

    // ================================================================
    //  TAMPILAN MENU UTAMA
    // ================================================================
    static void tampilMenuUtama() {
        System.out.println("\n+================================================+");
        System.out.println("|     RESTORAN NUSANTARA JAYA - MENU UTAMA       |");
        System.out.println("+================================================+");
        System.out.println("| 1. Tampilkan Menu Restoran                     |");
        System.out.println("| 2. Tambah Item Menu Baru                       |");
        System.out.println("| 3. Buat Pesanan & Cetak Struk                  |");
        System.out.println("| 4. Lihat Riwayat Struk (dari file)             |");
        System.out.println("| 5. Simpan Menu ke File                         |");
        System.out.println("| 6. Muat Menu dari File                         |");
        System.out.println("| 7. Keluar                                      |");
        System.out.println("+================================================+");
    }

    static void muatMenuAwal() {
        try {
            menu.muatDariFile(FILE_MENU);
            if (menu.getJumlahItem() == 0) {
                System.out.println("[INFO] " + FILE_MENU + " kosong, memuat menu default.");
                inisialisasiMenuDefault();
            } else {
                System.out.println("[INFO] Menu berhasil dimuat dari " + FILE_MENU
                        + " (" + menu.getJumlahItem() + " item).");
            }
        } catch (IOException e) {
            System.out.println("[INFO] File " + FILE_MENU + " tidak ditemukan, memuat menu default.");
            inisialisasiMenuDefault();
        }
    }

    /** Mengisi daftar menu dengan data default (4 makanan, 4 minuman, 2 diskon) */
    static void inisialisasiMenuDefault() {
        menu.tambahItem(new Makanan("Nasi Padang", 25000, "Makanan Berat"));
        menu.tambahItem(new Makanan("Ayam Goreng", 20000, "Makanan Berat"));
        menu.tambahItem(new Makanan("Mie Goreng",  18000, "Makanan Berat"));
        menu.tambahItem(new Makanan("Gado-Gado",   15000, "Makanan Berat"));

        menu.tambahItem(new Minuman("Es Teh Manis",  8000, "Dingin"));
        menu.tambahItem(new Minuman("Jus Alpukat",  15000, "Dingin"));
        menu.tambahItem(new Minuman("Es Jeruk",     10000, "Dingin"));
        menu.tambahItem(new Minuman("Air Mineral",   5000, "Dingin"));

        menu.tambahItem(new Diskon("Diskon Member", 10));
        menu.tambahItem(new Diskon("Diskon Akhir Pekan", 15));
    }

    static void tambahItemMenu() {
        System.out.println("\n--- TAMBAH ITEM MENU BARU ---");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("3. Diskon");

        int jenis = bacaInt("Pilih jenis item [1-3] : ");

        // Validasi jenis dengan struktur perulangan: ulangi jika tidak valid
        while (jenis < 1 || jenis > 3) {
            System.out.println("[!] Jenis tidak valid. Masukkan 1, 2, atau 3.");
            jenis = bacaInt("Pilih jenis item [1-3] : ");
        }

        System.out.print("Nama          : ");
        String nama = sc.nextLine().trim();

        switch (jenis) {
            case 1: { // Makanan
                double harga = bacaDouble("Harga (Rp)    : ");
                System.out.print("Jenis Makanan (Berat/Ringan/Penutup, dll) : ");
                String jenisMakanan = sc.nextLine().trim();
                menu.tambahItem(new Makanan(nama, harga, jenisMakanan));
                System.out.println("[OK] Makanan \"" + nama + "\" berhasil ditambahkan ke menu.");
                break;
            }
            case 2: { // Minuman
                double harga = bacaDouble("Harga (Rp)    : ");
                System.out.print("Jenis Minuman (Dingin/Hangat/Jus, dll)    : ");
                String jenisMinuman = sc.nextLine().trim();
                menu.tambahItem(new Minuman(nama, harga, jenisMinuman));
                System.out.println("[OK] Minuman \"" + nama + "\" berhasil ditambahkan ke menu.");
                break;
            }
            case 3: { // Diskon
                double diskon = bacaDouble("Besar diskon (%) : ");
                menu.tambahItem(new Diskon(nama, diskon));
                System.out.println("[OK] Diskon \"" + nama + "\" berhasil ditambahkan ke menu.");
                break;
            }
        }
    }
    
    static void buatPesanan() {
        if (menu.getJumlahItem() == 0) {
            System.out.println("\n[INFO] Daftar menu masih kosong. Tambahkan menu terlebih dahulu.");
            return;
        }

        Pesanan pesanan = new Pesanan();

        System.out.println("\n--- BUAT PESANAN BARU ---");
        menu.tampilkanMenu();

        // ---- Loop input item pesanan ----
        boolean lanjut = true;
        while (lanjut) {
            System.out.println("\nMasukkan nomor menu yang ingin dipesan, atau 0 untuk selesai.");
            int nomor = bacaInt("Nomor menu : ");

            if (nomor == 0) {
                lanjut = false;
                continue;
            }

            try {
                MenuItem item = menu.cariItem(nomor);

                // Item bertipe Diskon tidak bisa dipesan langsung
                if (item instanceof Diskon) {
                    System.out.println("[!] Item nomor " + nomor + " adalah Diskon/Promo, "
                            + "bukan menu makanan/minuman. Diskon dapat dipilih nanti.");
                    continue;
                }

                int jumlah = bacaInt("Jumlah     : ");
                while (jumlah <= 0) {
                    System.out.println("[!] Jumlah harus lebih dari 0.");
                    jumlah = bacaInt("Jumlah     : ");
                }

                pesanan.tambahItemPesanan(new ItemPesanan(item, jumlah));
                System.out.printf("[OK] %s x%d ditambahkan ke pesanan.%n", item.getNama(), jumlah);

            } catch (MenuTidakDitemukanException e) {
                // Exception ditangkap dan ditampilkan, lalu input diulang
                System.out.println("[!] " + e.getMessage());
            }
        }

        if (pesanan.isKosong()) {
            System.out.println("\n[INFO] Tidak ada item yang dipesan. Pesanan dibatalkan.");
            return;
        }

        // ---- Tawarkan penerapan diskon ----
        tawarkanDiskon(pesanan);

        // ---- Cetak & simpan struk ----
        String teksStruk = buatTeksStruk(pesanan);
        System.out.println(teksStruk);
        simpanStruk(teksStruk);
    }

    /**
     * Menanyakan apakah pelanggan ingin menerapkan diskon yang tersedia
     * pada daftar menu, lalu menyimpannya ke objek Pesanan.
     */
    static void tawarkanDiskon(Pesanan pesanan) {
        // Kumpulkan semua item Diskon yang ada di menu
        ArrayList<Diskon> daftarDiskon = new ArrayList<>();
        for (MenuItem item : menu.getDaftarMenu()) {
            if (item instanceof Diskon) {
                daftarDiskon.add((Diskon) item);
            }
        }

        if (daftarDiskon.isEmpty()) {
            return; // tidak ada diskon tersedia, lanjut tanpa diskon
        }

        System.out.print("\nApakah ingin menerapkan diskon/promo? (Ya/Tidak) : ");
        String jawab = sc.nextLine().trim();

        // Ulangi input jika bukan Ya/Tidak
        while (!jawab.equalsIgnoreCase("Ya") && !jawab.equalsIgnoreCase("Tidak")) {
            System.out.println("[!] Masukkan 'Ya' atau 'Tidak'.");
            System.out.print("Apakah ingin menerapkan diskon/promo? (Ya/Tidak) : ");
            jawab = sc.nextLine().trim();
        }

        if (jawab.equalsIgnoreCase("Tidak")) {
            return;
        }

        // Tampilkan daftar diskon yang tersedia
        System.out.println("\nDaftar Diskon/Promo Tersedia:");
        for (int i = 0; i < daftarDiskon.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarDiskon.get(i).tampilMenu();
        }

        int pilih = bacaInt("Pilih nomor diskon : ");
        while (pilih < 1 || pilih > daftarDiskon.size()) {
            System.out.println("[!] Nomor tidak valid. Masukkan 1-" + daftarDiskon.size() + ".");
            pilih = bacaInt("Pilih nomor diskon : ");
        }

        pesanan.setDiskonDigunakan(daftarDiskon.get(pilih - 1));
        System.out.println("[OK] Diskon \"" + daftarDiskon.get(pilih - 1).getNama() + "\" diterapkan.");
    }

    /**
     * Menyusun teks struk pembayaran lengkap berdasarkan objek Pesanan.
     * Menggunakan LOOP untuk mencetak setiap item pesanan.
     */
    static String buatTeksStruk(Pesanan pesanan) {
        StringBuilder sb = new StringBuilder();

        sb.append("\n+================================================+\n");
        sb.append("|              STRUK PEMBAYARAN                  |\n");
        sb.append("|          Restoran Nusantara Jaya               |\n");
        sb.append("|       Jl. Sudirman No. 45, Bandung             |\n");
        sb.append("+================================================+\n");
        sb.append("| ITEM PESANAN                                   |\n");
        sb.append("+------------------------------------------------+\n");

        for (ItemPesanan ip : pesanan.getDaftarPesanan()) {
            sb.append(String.format("  %-22s%n", ip.getMenuItem().getNama()));
            sb.append(String.format("    %d x Rp %-10s = Rp %s%n",
                    ip.getJumlah(),
                    formatRupiah(ip.getMenuItem().getHarga()),
                    formatRupiah(ip.getSubtotal())));
        }

        sb.append("+------------------------------------------------+\n");
        sb.append(String.format("  Subtotal                    : Rp %s%n",
                formatRupiah(pesanan.getSubtotal())));

        if (pesanan.getDiskonDigunakan() != null) {
            sb.append("  ------------------------------------------------\n");
            sb.append(String.format("  ** %s (%.0f%%)%n",
                    pesanan.getDiskonDigunakan().getNama(),
                    pesanan.getDiskonDigunakan().getDiskon()));
            sb.append(String.format("  Potongan Diskon             : Rp %s%n",
                    formatRupiah(pesanan.getPotonganDiskon())));
        }

        sb.append("  ------------------------------------------------\n");
        sb.append(String.format("  Subtotal Setelah Diskon     : Rp %s%n",
                formatRupiah(pesanan.getSubtotalSetelahDiskon())));
        sb.append(String.format("  Pajak (10%%)                 : Rp %s%n",
                formatRupiah(pesanan.getPajak())));
        sb.append(String.format("  Biaya Layanan               : Rp %s%n",
                formatRupiah(pesanan.getBiayaLayanan())));
        sb.append("+================================================+\n");
        sb.append(String.format("  TOTAL PEMBAYARAN            : Rp %s%n",
                formatRupiah(pesanan.getTotalAkhir())));
        sb.append("+================================================+\n");
        sb.append("    Terima kasih telah makan di tempat kami!\n");
        sb.append("              Selamat menikmati!\n");
        sb.append("+================================================+\n");

        return sb.toString();
    }

    static void lihatRiwayatStruk() {
        System.out.println("\n--- RIWAYAT STRUK PESANAN (" + FILE_STRUK + ") ---");
        File file = new File(FILE_STRUK);

        if (!file.exists()) {
            System.out.println("[INFO] Belum ada riwayat struk. File " + FILE_STRUK + " tidak ditemukan.");
            return;
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String baris;
            boolean adaIsi = false;

            while ((baris = br.readLine()) != null) {
                System.out.println(baris);
                adaIsi = true;
            }
            br.close();

            if (!adaIsi) {
                System.out.println("[INFO] File struk masih kosong.");
            }
        } catch (IOException e) {
            System.out.println("[!] Gagal membaca file struk: " + e.getMessage());
        }
    }

    /** Menambahkan (append) teks struk ke file struk.txt */
    static void simpanStruk(String teksStruk) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_STRUK, true)); // true = append
            bw.write(teksStruk);
            bw.write("\n");
            bw.close();
            System.out.println("[INFO] Struk berhasil disimpan ke " + FILE_STRUK);
        } catch (IOException e) {
            System.out.println("[!] Gagal menyimpan struk: " + e.getMessage());
        }
    }

    static void simpanMenu() {
        try {
            menu.simpanKeFile(FILE_MENU);
            System.out.println("[OK] Menu berhasil disimpan ke " + FILE_MENU
                    + " (" + menu.getJumlahItem() + " item).");
        } catch (IOException e) {
            System.out.println("[!] Gagal menyimpan menu: " + e.getMessage());
        }
    }

    static void muatMenuDariFile() {
        try {
            menu.muatDariFile(FILE_MENU);
            System.out.println("[OK] Menu berhasil dimuat dari " + FILE_MENU
                    + " (" + menu.getJumlahItem() + " item).");
        } catch (IOException e) {
            System.out.println("[!] Gagal memuat menu: " + e.getMessage()
                    + " (file mungkin belum pernah disimpan)");
        }
    }

    public static String formatRupiah(double angka) {
        return String.format(new Locale("id", "ID"), "%,.0f", angka);
    }

    static int bacaInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("[!] Input tidak valid. Masukkan bilangan bulat.");
            }
        }
    }

    static double bacaDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                double nilai = Double.parseDouble(input);
                if (nilai < 0) {
                    System.out.println("[!] Nilai tidak boleh negatif.");
                    continue;
                }
                return nilai;
            } catch (NumberFormatException e) {
                System.out.println("[!] Input tidak valid. Masukkan angka.");
            }
        }
    }
}
