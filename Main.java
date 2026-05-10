import java.util.Scanner;

/**
 * ============================================================
 *   Aplikasi Restoran Sederhana - Nusantara Jaya
 * ============================================================
 */
public class Main {

    // ----------------------------------------------------------------
    //  DATA MENU RESTORAN  (4 Makanan + 4 Minuman)
    // ----------------------------------------------------------------
    static final int TOTAL_MENU = 8;
    static Menu[] daftarMenu    = new Menu[TOTAL_MENU];

    // ----------------------------------------------------------------
    //  DATA PESANAN  (maksimal 4 item)
    // ----------------------------------------------------------------
    static final int MAKS_PESAN = 4;
    static String[]  namaOrder  = new String[MAKS_PESAN];
    static int[]     jmlOrder   = new int[MAKS_PESAN];
    static int[]     hargaOrder = new int[MAKS_PESAN];
    static int       jumlahItem = 0;    // berapa item yang sudah dipesan

    // Counter nomor urut untuk tampil menu (per-kategori)
    static int nomorUrut = 1;

    // ================================================================
    //  1. INISIALISASI MENU
    // ================================================================
    static void inisialisasiMenu() {
        // ---------- MAKANAN ----------
        daftarMenu[0] = new Menu("Nasi Padang",  25000, "Makanan");
        daftarMenu[1] = new Menu("Ayam Goreng",  20000, "Makanan");
        daftarMenu[2] = new Menu("Mie Goreng",   18000, "Makanan");
        daftarMenu[3] = new Menu("Gado-Gado",    15000, "Makanan");
        // ---------- MINUMAN ----------
        daftarMenu[4] = new Menu("Es Teh Manis",  8000, "Minuman");
        daftarMenu[5] = new Menu("Jus Alpukat",  15000, "Minuman");
        daftarMenu[6] = new Menu("Es Jeruk",     10000, "Minuman");
        daftarMenu[7] = new Menu("Air Mineral",   5000, "Minuman");
    }

    // ================================================================
    //  2. TAMPILKAN DAFTAR MENU  (dikelompokkan per kategori)
    // ================================================================
    static void tampilkanMenu() {
        System.out.println("+================================================+");
        System.out.println("|       DAFTAR MENU RESTORAN NUSANTARA JAYA      |");
        System.out.println("+================================================+");

        // --- Kelompok MAKANAN ---
        System.out.println("+------+---------------------+----------------+");
        System.out.println("|              MAKANAN                         |");
        System.out.println("+------+---------------------+----------------+");
        System.out.println("| No.  | Nama Menu           | Harga          |");
        System.out.println("+------+---------------------+----------------+");
        nomorUrut = 1;
        tampilkanItemMenu(0, "Makanan");
        System.out.println("+------+---------------------+----------------+");

        System.out.println();

        // --- Kelompok MINUMAN ---
        System.out.println("+------+---------------------+----------------+");
        System.out.println("|              MINUMAN                         |");
        System.out.println("+------+---------------------+----------------+");
        System.out.println("| No.  | Nama Menu           | Harga          |");
        System.out.println("+------+---------------------+----------------+");
        nomorUrut = 1;   // reset agar nomor mulai dari 1 lagi
        tampilkanItemMenu(0, "Minuman");
        System.out.println("+------+---------------------+----------------+");
        System.out.println();
    }

    /**
     * Menampilkan item menu berdasarkan kategori secara REKURSIF.
     */
    static void tampilkanItemMenu(int index, String kategori) {
        if (index >= TOTAL_MENU) return;

        if (daftarMenu[index].kategori.equals(kategori)) {
            System.out.printf("| %-4d | %-19s | Rp %-11s|%n",
                    nomorUrut,
                    daftarMenu[index].nama,
                    formatRupiah(daftarMenu[index].harga));
            nomorUrut++;
        }
        tampilkanItemMenu(index + 1, kategori);
    }

    // ================================================================
    //  3. CARI MENU BERDASARKAN NAMA  (REKURSIF, case-insensitive)
    // ================================================================
    static int cariMenu(String nama, int index) {
        if (index >= TOTAL_MENU) return -1;
        if (daftarMenu[index].nama.equalsIgnoreCase(nama)) return index;
        return cariMenu(nama, index + 1);
    }

    // ================================================================
    //  4. INPUT PESANAN  (REKURSIF, maksimal MAKS_PESAN item)
    // ================================================================
    static void inputPesanan(Scanner sc, int orderKe) {
        if (orderKe > MAKS_PESAN) {
            System.out.println("\n[INFO] Batas maksimal " + MAKS_PESAN + " item pesanan telah tercapai.");
            return;
        }

        System.out.println("\n------------------------------------------");
        System.out.println("  Pesanan ke-" + orderKe + "  (ketik 'selesai' untuk berhenti)");
        System.out.print("  Nama Menu  : ");
        String inputNama = sc.nextLine().trim();

        if (inputNama.equalsIgnoreCase("selesai")) {
            return;
        }

        int idxMenu = cariMenu(inputNama, 0);

        if (idxMenu == -1) {
            System.out.println("  [!] Menu \"" + inputNama + "\" tidak ditemukan. Silakan coba lagi.");
            inputPesanan(sc, orderKe);   // ulangi input pada urutan yang sama
            return;
        }

        System.out.print("  Jumlah     : ");
        String inputJml = sc.nextLine().trim();

        if (!inputJml.matches("\\d+") || Integer.parseInt(inputJml) <= 0) {
            System.out.println("  [!] Jumlah tidak valid. Masukkan bilangan bulat positif.");
            inputPesanan(sc, orderKe);   // ulangi input
            return;
        }

        int jumlah = Integer.parseInt(inputJml);

        // Simpan pesanan ke array
        namaOrder[orderKe - 1]  = daftarMenu[idxMenu].nama;
        jmlOrder[orderKe - 1]   = jumlah;
        hargaOrder[orderKe - 1] = daftarMenu[idxMenu].harga;
        jumlahItem = orderKe;

        System.out.printf("  [OK] %s x%d berhasil ditambahkan ke pesanan.%n",
                daftarMenu[idxMenu].nama, jumlah);

        inputPesanan(sc, orderKe + 1);   // lanjut item berikutnya
    }

    // ================================================================
    //  5. HITUNG SUBTOTAL  (REKURSIF)
    // ================================================================
    static int hitungSubtotal(int index) {
        if (index >= jumlahItem) return 0;
        return (jmlOrder[index] * hargaOrder[index]) + hitungSubtotal(index + 1);
    }

    // ================================================================
    //  6. CARI MINUMAN TERMURAH DALAM PESANAN  (REKURSIF)
    //     Mengembalikan indeks dalam array pesanan
    // ================================================================
    static int cariMinumanTermurah(int orderIdx, int minHarga, int minOrdIdx) {
        if (orderIdx >= jumlahItem) return minOrdIdx;

        int menuIdx = cariMenu(namaOrder[orderIdx], 0);
        if (menuIdx != -1 && daftarMenu[menuIdx].kategori.equals("Minuman")) {
            if (minOrdIdx == -1 || hargaOrder[orderIdx] < minHarga) {
                return cariMinumanTermurah(orderIdx + 1, hargaOrder[orderIdx], orderIdx);
            }
        }
        return cariMinumanTermurah(orderIdx + 1, minHarga, minOrdIdx);
    }

    // ================================================================
    //  7. CETAK ITEM PESANAN  (REKURSIF)
    // ================================================================
    static void cetakItemPesanan(int index) {
        if (index >= jumlahItem) return;

        int totalPerItem = jmlOrder[index] * hargaOrder[index];
        System.out.printf("  %-22s%n", namaOrder[index]);
        System.out.printf("    %d x Rp %-10s = Rp %s%n",
                jmlOrder[index],
                formatRupiah(hargaOrder[index]),
                formatRupiah(totalPerItem));

        cetakItemPesanan(index + 1);
    }

    // ================================================================
    //  8. CETAK STRUK PESANAN  (termasuk perhitungan total biaya)
    // ================================================================
    static void cetakStruk() {
        int subtotal       = hitungSubtotal(0);
        int biayaPelayanan = 20000;

        // ---- Keputusan 1: Diskon 10% jika subtotal > Rp 100.000 ----
        boolean adaDiskon10 = subtotal > 100000;
        int     nilaiDiskon = adaDiskon10 ? subtotal / 10 : 0;

        // ---- Keputusan 2: Buy 1 Get 1 jika subtotal > Rp 50.000 ----
        boolean adaBuy1Get1        = subtotal > 50000;
        int     idxMinumanGratis   = -1;
        int     nilaiMinumanGratis = 0;
        String  namaMinumanGratis  = "-";

        if (adaBuy1Get1) {
            idxMinumanGratis = cariMinumanTermurah(0, Integer.MAX_VALUE, -1);
            if (idxMinumanGratis != -1) {
                nilaiMinumanGratis = hargaOrder[idxMinumanGratis]; // 1 unit gratis
                namaMinumanGratis  = namaOrder[idxMinumanGratis];
            }
        }

        // ---- Subtotal setelah semua diskon ----
        int subtotalSetelahDiskon = subtotal - nilaiDiskon - nilaiMinumanGratis;

        // ---- Pajak 10% dihitung dari subtotal setelah diskon ----
        int biayaPajak = subtotalSetelahDiskon / 10;

        // ---- Total akhir ----
        int totalAkhir = subtotalSetelahDiskon + biayaPajak + biayaPelayanan;

        // ======== TAMPILKAN STRUK ========
        System.out.println();
        System.out.println("+================================================+");
        System.out.println("|              STRUK PEMBAYARAN                  |");
        System.out.println("|          Restoran Nusantara Jaya               |");
        System.out.println("|       Jl. Sudirman No. 45, Bandung             |");
        System.out.println("+================================================+");
        System.out.println("| ITEM PESANAN                                   |");
        System.out.println("+------------------------------------------------+");

        cetakItemPesanan(0);

        System.out.println("+------------------------------------------------+");
        System.out.printf("  Subtotal                    : Rp %s%n",
                formatRupiah(subtotal));

        // Tampilkan info diskon jika ada
        if (adaDiskon10) {
            System.out.println("  ------------------------------------------------");
            System.out.println("  ** DISKON 10% aktif (Subtotal > Rp 100.000)");
            System.out.printf("  Potongan Diskon 10%%         : Rp %s%n",
                    formatRupiah(nilaiDiskon));
        }

        // Tampilkan info Buy 1 Get 1 jika ada
        if (adaBuy1Get1 && idxMinumanGratis != -1) {
            System.out.println("  ------------------------------------------------");
            System.out.println("  ** PROMO BUY 1 GET 1 MINUMAN aktif");
            System.out.println("     (Subtotal > Rp 50.000)");
            System.out.printf("     1x %-20s => GRATIS%n", namaMinumanGratis);
            System.out.printf("  Potongan Buy 1 Get 1        : Rp %s%n",
                    formatRupiah(nilaiMinumanGratis));
        }

        System.out.println("  ------------------------------------------------");
        System.out.printf("  Subtotal Setelah Diskon     : Rp %s%n",
                formatRupiah(subtotalSetelahDiskon));
        System.out.printf("  Pajak (10%%)                 : Rp %s%n",
                formatRupiah(biayaPajak));
        System.out.printf("  Biaya Pelayanan             : Rp %s%n",
                formatRupiah(biayaPelayanan));
        System.out.println("+================================================+");
        System.out.printf("  TOTAL PEMBAYARAN            : Rp %s%n",
                formatRupiah(totalAkhir));
        System.out.println("+================================================+");
        System.out.println("    Terima kasih telah makan di tempat kami!");
        System.out.println("              Selamat menikmati!");
        System.out.println("+================================================+");
    }

    // ================================================================
    //  HELPER : Format angka ke Rupiah  (contoh: 25000 -> "25.000")
    //           Menggunakan REKURSI untuk sisipkan titik tiap 3 digit
    // ================================================================
    static String formatRupiah(int angka) {
        return formatRupiahRekursif(String.valueOf(angka));
    }

    static String formatRupiahRekursif(String angka) {
        if (angka.length() <= 3) return angka;
        return formatRupiahRekursif(angka.substring(0, angka.length() - 3))
                + "."
                + angka.substring(angka.length() - 3);
    }

    // ================================================================
    //  MAIN  -  Alur utama program
    // ================================================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Inisialisasi data menu restoran
        inisialisasiMenu();

        // Sambutan
        System.out.println("+================================================+");
        System.out.println("|  Selamat Datang di Restoran Nusantara Jaya!    |");
        System.out.println("+================================================+");

        // Tampilkan daftar menu
        tampilkanMenu();

        // Terima input pesanan
        System.out.println("+================================================+");
        System.out.println("|  Silakan masukkan pesanan Anda (maks. 4 item)  |");
        System.out.println("|  Ketik 'selesai' untuk mengakhiri pemesanan    |");
        System.out.println("+================================================+");

        inputPesanan(sc, 1);

        // Keputusan: ada pesanan atau tidak
        if (jumlahItem == 0) {
            System.out.println("\n  Tidak ada pesanan. Sampai jumpa!");
        } else {
            cetakStruk();
        }

        sc.close();
    }
}
