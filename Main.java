import java.util.Scanner;

/**
 * ============================================================
 *   Aplikasi Restoran Sederhana - Nusantara Jaya
 * ============================================================
 *  Fitur :
 *    1. Menu Utama  → Pemesanan Pelanggan / Pengelolaan Menu / Keluar
 *    2. Pemesanan Pelanggan : pesan maks 4 item, hitung biaya, cetak struk
 *       - Diskon 10% jika subtotal > Rp 100.000
 *       - Buy 1 Get 1 minuman termurah jika subtotal > Rp 50.000
 *       - Pajak 10% + biaya pelayanan Rp 20.000
 *    3. Pengelolaan Menu (Pemilik):
 *       - Tambah menu baru
 *       - Ubah harga menu  (pilih nomor → konfirmasi)
 *       - Hapus menu        (pilih nomor → konfirmasi)
 *       - Kembali ke menu utama
 *
 *  Catatan : Tidak menggunakan struktur pengulangan (loop).
 *            Semua iterasi / navigasi dilakukan dengan REKURSI.
 * ============================================================
 */
public class Main {

    // ----------------------------------------------------------------
    //  DATA MENU RESTORAN
    //  Kapasitas array cukup besar untuk penambahan dinamis
    // ----------------------------------------------------------------
    static final int KAPASITAS_MENU = 30;
    static Menu[]    daftarMenu     = new Menu[KAPASITAS_MENU];
    static int       jumlahMenu     = 0;      // jumlah menu aktual saat ini

    // ----------------------------------------------------------------
    //  DATA PESANAN  (maks 4 item)
    // ----------------------------------------------------------------
    static final int MAKS_PESAN = 4;
    static String[]  namaOrder  = new String[MAKS_PESAN];
    static int[]     jmlOrder   = new int[MAKS_PESAN];
    static int[]     hargaOrder = new int[MAKS_PESAN];
    static int       jumlahItem = 0;

    // ----------------------------------------------------------------
    //  HELPER: counter nomor urut tampilan per-kategori
    // ----------------------------------------------------------------
    static int nomorUrut = 1;

    // ================================================================
    //  INISIALISASI DATA MENU AWAL
    // ================================================================
    static void inisialisasiMenu() {
        daftarMenu[0] = new Menu("Nasi Padang",  25000, "Makanan");
        daftarMenu[1] = new Menu("Ayam Goreng",  20000, "Makanan");
        daftarMenu[2] = new Menu("Mie Goreng",   18000, "Makanan");
        daftarMenu[3] = new Menu("Gado-Gado",    15000, "Makanan");
        daftarMenu[4] = new Menu("Es Teh Manis",  8000, "Minuman");
        daftarMenu[5] = new Menu("Jus Alpukat",  15000, "Minuman");
        daftarMenu[6] = new Menu("Es Jeruk",     10000, "Minuman");
        daftarMenu[7] = new Menu("Air Mineral",   5000, "Minuman");
        jumlahMenu = 8;
    }

    // ================================================================
    //  HELPER: Format angka ke Rupiah  (REKURSIF)
    //  contoh: 25000 -> "25.000"
    // ================================================================
    static String formatRupiah(int angka) {
        return formatRupiahRekursif(String.valueOf(angka));
    }

    static String formatRupiahRekursif(String s) {
        if (s.length() <= 3) return s;
        return formatRupiahRekursif(s.substring(0, s.length() - 3))
               + "." + s.substring(s.length() - 3);
    }

    // ================================================================
    //  CARI MENU BERDASARKAN NAMA  (REKURSIF, case-insensitive)
    // ================================================================
    static int cariMenu(String nama, int index) {
        if (index >= jumlahMenu) return -1;
        if (daftarMenu[index].nama.equalsIgnoreCase(nama)) return index;
        return cariMenu(nama, index + 1);
    }

    // ================================================================
    //  TAMPILKAN MENU UNTUK PELANGGAN  (dikelompokkan per kategori)
    // ================================================================
    static void tampilkanMenuPelanggan() {
        System.out.println("+================================================+");
        System.out.println("|       DAFTAR MENU RESTORAN NUSANTARA JAYA      |");
        System.out.println("+================================================+");

        System.out.println("+------+---------------------+----------------+");
        System.out.println("|                   MAKANAN                   |");
        System.out.println("+------+---------------------+----------------+");
        System.out.println("| No.  | Nama Menu           | Harga          |");
        System.out.println("+------+---------------------+----------------+");
        nomorUrut = 1;
        tampilkanItemKategori(0, "Makanan");
        System.out.println("+------+---------------------+----------------+");

        System.out.println();

        System.out.println("+------+---------------------+----------------+");
        System.out.println("|                   MINUMAN                   |");
        System.out.println("+------+---------------------+----------------+");
        System.out.println("| No.  | Nama Menu           | Harga          |");
        System.out.println("+------+---------------------+----------------+");
        nomorUrut = 1;
        tampilkanItemKategori(0, "Minuman");
        System.out.println("+------+---------------------+----------------+");
        System.out.println();
    }

    /** Cetak baris menu per-kategori – REKURSIF */
    static void tampilkanItemKategori(int index, String kategori) {
        if (index >= jumlahMenu) return;
        if (daftarMenu[index].kategori.equals(kategori)) {
            System.out.printf("| %-4d | %-19s | Rp %-11s|%n",
                    nomorUrut, daftarMenu[index].nama,
                    formatRupiah(daftarMenu[index].harga));
            nomorUrut++;
        }
        tampilkanItemKategori(index + 1, kategori);
    }

    // ================================================================
    //  TAMPILKAN MENU UNTUK PENGELOLA  (daftar rata / bernomor global)
    // ================================================================
    static void tampilkanMenuPengelola() {
        System.out.println("+====+============+=====================+=============+");
        System.out.println("| No | Kategori   | Nama Menu           | Harga       |");
        System.out.println("+====+============+=====================+=============+");
        tampilkanItemPengelola(0);
        System.out.println("+----+------------+---------------------+-------------+");
    }

    /** Cetak baris daftar menu pengelola – REKURSIF */
    static void tampilkanItemPengelola(int index) {
        if (index >= jumlahMenu) return;
        System.out.printf("| %-2d | %-10s | %-19s | Rp %-8s|%n",
                index + 1,
                daftarMenu[index].kategori,
                daftarMenu[index].nama,
                formatRupiah(daftarMenu[index].harga));
        tampilkanItemPengelola(index + 1);
    }

    // ================================================================
    //  *** MENU UTAMA ***
    //  Titik masuk navigasi – REKURSIF (kembali ke sini setelah sub-menu)
    // ================================================================
    static void menuUtama(Scanner sc) {
        System.out.println();
        System.out.println("+================================================+");
        System.out.println("|       RESTORAN NUSANTARA JAYA                  |");
        System.out.println("|       Jl. Sudirman No. 45, Bandung             |");
        System.out.println("+================================================+");
        System.out.println("|  MENU UTAMA                                    |");
        System.out.println("|  1. Pemesanan Pelanggan                        |");
        System.out.println("|  2. Pengelolaan Menu  (Pemilik)                |");
        System.out.println("|  3. Keluar                                     |");
        System.out.println("+================================================+");
        System.out.print("  Pilihan Anda [1-3] : ");
        String pilihan = sc.nextLine().trim();

        if (pilihan.equals("1")) {
            menuPelanggan(sc);
            menuUtama(sc);       // kembali ke menu utama setelah selesai

        } else if (pilihan.equals("2")) {
            menuPengelola(sc);
            menuUtama(sc);       // kembali ke menu utama setelah selesai

        } else if (pilihan.equals("3")) {
            System.out.println("\n  Terima kasih. Sampai jumpa!");
            System.out.println("+================================================+");

        } else {
            System.out.println("  [!] Pilihan tidak valid. Masukkan angka 1, 2, atau 3.");
            menuUtama(sc);       // minta input ulang
        }
    }

    // ================================================================
    //  *** SUB-MENU PELANGGAN ***
    // ================================================================
    static void menuPelanggan(Scanner sc) {
        System.out.println();
        System.out.println("+================================================+");
        System.out.println("|          PEMESANAN PELANGGAN                   |");
        System.out.println("+================================================+");

        tampilkanMenuPelanggan();

        System.out.println("+================================================+");
        System.out.println("|  Silakan masukkan pesanan (maks. 4 item)       |");
        System.out.println("|  Ketik 'selesai' untuk mengakhiri pemesanan    |");
        System.out.println("+================================================+");

        // Reset data pesanan setiap sesi baru
        jumlahItem = 0;
        inputPesanan(sc, 1);

        if (jumlahItem == 0) {
            System.out.println("\n  Tidak ada pesanan yang dimasukkan.");
        } else {
            cetakStruk();
        }

        System.out.println("\n  Menekan Enter untuk kembali ke Menu Utama...");
        sc.nextLine();
    }

    // ----------------------------------------------------------------
    //  Input pesanan pelanggan – REKURSIF
    // ----------------------------------------------------------------
    static void inputPesanan(Scanner sc, int orderKe) {
        if (orderKe > MAKS_PESAN) {
            System.out.println("\n  [INFO] Batas maksimal " + MAKS_PESAN + " item telah tercapai.");
            return;
        }

        System.out.println("\n  ------------------------------------------");
        System.out.println("  Pesanan ke-" + orderKe + "  (ketik 'selesai' untuk berhenti)");
        System.out.print("  Nama Menu  : ");
        String inputNama = sc.nextLine().trim();

        if (inputNama.equalsIgnoreCase("selesai")) return;

        int idxMenu = cariMenu(inputNama, 0);
        if (idxMenu == -1) {
            System.out.println("  [!] Menu \"" + inputNama + "\" tidak ditemukan. Coba lagi.");
            inputPesanan(sc, orderKe);
            return;
        }

        System.out.print("  Jumlah     : ");
        String inputJml = sc.nextLine().trim();
        if (!inputJml.matches("\\d+") || Integer.parseInt(inputJml) <= 0) {
            System.out.println("  [!] Jumlah tidak valid. Masukkan bilangan bulat positif.");
            inputPesanan(sc, orderKe);
            return;
        }

        int jumlah = Integer.parseInt(inputJml);
        namaOrder[orderKe - 1]  = daftarMenu[idxMenu].nama;
        jmlOrder[orderKe - 1]   = jumlah;
        hargaOrder[orderKe - 1] = daftarMenu[idxMenu].harga;
        jumlahItem = orderKe;

        System.out.printf("  [OK] %s x%d berhasil ditambahkan.%n",
                daftarMenu[idxMenu].nama, jumlah);
        inputPesanan(sc, orderKe + 1);
    }

    // ----------------------------------------------------------------
    //  Hitung subtotal pesanan – REKURSIF
    // ----------------------------------------------------------------
    static int hitungSubtotal(int index) {
        if (index >= jumlahItem) return 0;
        return (jmlOrder[index] * hargaOrder[index]) + hitungSubtotal(index + 1);
    }

    // ----------------------------------------------------------------
    //  Cari minuman termurah dalam pesanan untuk promo B1G1 – REKURSIF
    // ----------------------------------------------------------------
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

    // ----------------------------------------------------------------
    //  Cetak baris item pesanan di struk – REKURSIF
    // ----------------------------------------------------------------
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

    // ----------------------------------------------------------------
    //  Cetak struk pembayaran lengkap
    // ----------------------------------------------------------------
    static void cetakStruk() {
        int subtotal       = hitungSubtotal(0);
        int biayaPelayanan = 20000;

        // Keputusan 1 : Diskon 10% jika subtotal > Rp 100.000
        boolean adaDiskon10 = subtotal > 100000;
        int     nilaiDiskon = adaDiskon10 ? subtotal / 10 : 0;

        // Keputusan 2 : Buy 1 Get 1 minuman termurah jika subtotal > Rp 50.000
        boolean adaBuy1Get1        = subtotal > 50000;
        int     idxMinumanGratis   = -1;
        int     nilaiMinumanGratis = 0;
        String  namaMinumanGratis  = "-";

        if (adaBuy1Get1) {
            idxMinumanGratis = cariMinumanTermurah(0, Integer.MAX_VALUE, -1);
            if (idxMinumanGratis != -1) {
                nilaiMinumanGratis = hargaOrder[idxMinumanGratis];
                namaMinumanGratis  = namaOrder[idxMinumanGratis];
            }
        }

        int subtotalSetelahDiskon = subtotal - nilaiDiskon - nilaiMinumanGratis;
        int biayaPajak            = subtotalSetelahDiskon / 10;
        int totalAkhir            = subtotalSetelahDiskon + biayaPajak + biayaPelayanan;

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
        System.out.printf("  Subtotal                    : Rp %s%n", formatRupiah(subtotal));

        if (adaDiskon10) {
            System.out.println("  ------------------------------------------------");
            System.out.println("  ** DISKON 10% aktif (Subtotal > Rp 100.000)");
            System.out.printf("  Potongan Diskon 10%%         : Rp %s%n", formatRupiah(nilaiDiskon));
        }

        if (adaBuy1Get1 && idxMinumanGratis != -1) {
            System.out.println("  ------------------------------------------------");
            System.out.println("  ** PROMO BUY 1 GET 1 MINUMAN aktif");
            System.out.println("     (Subtotal > Rp 50.000)");
            System.out.printf("     1x %-20s => GRATIS%n", namaMinumanGratis);
            System.out.printf("  Potongan Buy 1 Get 1        : Rp %s%n", formatRupiah(nilaiMinumanGratis));
        }

        System.out.println("  ------------------------------------------------");
        System.out.printf("  Subtotal Setelah Diskon     : Rp %s%n", formatRupiah(subtotalSetelahDiskon));
        System.out.printf("  Pajak (10%%)                 : Rp %s%n", formatRupiah(biayaPajak));
        System.out.printf("  Biaya Pelayanan             : Rp %s%n", formatRupiah(biayaPelayanan));
        System.out.println("+================================================+");
        System.out.printf("  TOTAL PEMBAYARAN            : Rp %s%n", formatRupiah(totalAkhir));
        System.out.println("+================================================+");
        System.out.println("    Terima kasih telah makan di tempat kami!");
        System.out.println("              Selamat menikmati!");
        System.out.println("+================================================+");
    }

    // ================================================================
    //  *** SUB-MENU PENGELOLAAN MENU (PEMILIK) ***  – REKURSIF
    // ================================================================
    static void menuPengelola(Scanner sc) {
        System.out.println();
        System.out.println("+================================================+");
        System.out.println("|        MENU PENGELOLAAN  (Pemilik)             |");
        System.out.println("+================================================+");
        System.out.println("|  1. Tambah Menu Baru                           |");
        System.out.println("|  2. Ubah Harga Menu                            |");
        System.out.println("|  3. Hapus Menu                                 |");
        System.out.println("|  4. Kembali ke Menu Utama                      |");
        System.out.println("+================================================+");
        System.out.print("  Pilihan Anda [1-4] : ");
        String pilihan = sc.nextLine().trim();

        if (pilihan.equals("1")) {
            tambahMenu(sc);
            menuPengelola(sc);          // kembali ke menu pengelolaan

        } else if (pilihan.equals("2")) {
            ubahHarga(sc);
            menuPengelola(sc);          // kembali ke menu pengelolaan

        } else if (pilihan.equals("3")) {
            hapusMenu(sc);
            menuPengelola(sc);          // kembali ke menu pengelolaan

        } else if (pilihan.equals("4")) {
            System.out.println("  Kembali ke Menu Utama...");

        } else {
            System.out.println("  [!] Pilihan tidak valid. Masukkan angka 1, 2, 3, atau 4.");
            menuPengelola(sc);          // minta input ulang
        }
    }

    // ================================================================
    //  TAMBAH MENU BARU
    // ================================================================
    static void tambahMenu(Scanner sc) {
        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|            TAMBAH MENU BARU                    |");
        System.out.println("+------------------------------------------------+");

        // Cek kapasitas
        if (jumlahMenu >= KAPASITAS_MENU) {
            System.out.println("  [!] Kapasitas menu penuh (" + KAPASITAS_MENU + " item). Hapus menu dulu.");
            return;
        }

        // Input nama menu
        System.out.print("  Nama Menu    : ");
        String nama = sc.nextLine().trim();
        if (nama.isEmpty()) {
            System.out.println("  [!] Nama menu tidak boleh kosong.");
            tambahMenu(sc);
            return;
        }

        // Cek duplikat nama
        if (cariMenu(nama, 0) != -1) {
            System.out.println("  [!] Menu \"" + nama + "\" sudah ada. Gunakan nama lain.");
            tambahMenu(sc);
            return;
        }

        // Input harga
        System.out.print("  Harga (Rp)   : ");
        String inputHarga = sc.nextLine().trim();
        if (!inputHarga.matches("\\d+") || Integer.parseInt(inputHarga) <= 0) {
            System.out.println("  [!] Harga tidak valid. Masukkan bilangan bulat positif.");
            tambahMenu(sc);
            return;
        }
        int harga = Integer.parseInt(inputHarga);

        // Input kategori
        System.out.print("  Kategori     : (Makanan / Minuman) ");
        String kategori = sc.nextLine().trim();
        if (!kategori.equalsIgnoreCase("Makanan") && !kategori.equalsIgnoreCase("Minuman")) {
            System.out.println("  [!] Kategori tidak valid. Ketik 'Makanan' atau 'Minuman'.");
            tambahMenu(sc);
            return;
        }
        // Normalkan kapitalisasi
        kategori = kategori.substring(0, 1).toUpperCase() + kategori.substring(1).toLowerCase();

        // Konfirmasi
        System.out.println("\n  Data yang akan ditambahkan:");
        System.out.printf("  Nama     : %s%n", nama);
        System.out.printf("  Harga    : Rp %s%n", formatRupiah(harga));
        System.out.printf("  Kategori : %s%n", kategori);
        System.out.print("\n  Yakin ingin menambahkan? (Ya / Tidak) : ");
        String konfirmasi = sc.nextLine().trim();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            daftarMenu[jumlahMenu] = new Menu(nama, harga, kategori);
            jumlahMenu++;
            System.out.println("  [OK] Menu \"" + nama + "\" berhasil ditambahkan.");
        } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
            System.out.println("  [INFO] Penambahan menu dibatalkan.");
        } else {
            System.out.println("  [!] Input tidak valid. Ketik 'Ya' atau 'Tidak'.");
            // Ulangi hanya konfirmasi dengan data yang sudah ada
            konfirmasiTambah(sc, nama, harga, kategori);
        }
    }

    /** Konfirmasi ulang tambah menu jika input salah – REKURSIF */
    static void konfirmasiTambah(Scanner sc, String nama, int harga, String kategori) {
        System.out.print("  Yakin ingin menambahkan? (Ya / Tidak) : ");
        String konfirmasi = sc.nextLine().trim();
        if (konfirmasi.equalsIgnoreCase("Ya")) {
            daftarMenu[jumlahMenu] = new Menu(nama, harga, kategori);
            jumlahMenu++;
            System.out.println("  [OK] Menu \"" + nama + "\" berhasil ditambahkan.");
        } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
            System.out.println("  [INFO] Penambahan menu dibatalkan.");
        } else {
            System.out.println("  [!] Input tidak valid. Ketik 'Ya' atau 'Tidak'.");
            konfirmasiTambah(sc, nama, harga, kategori);
        }
    }

    // ================================================================
    //  UBAH HARGA MENU
    // ================================================================
    static void ubahHarga(Scanner sc) {
        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|              UBAH HARGA MENU                   |");
        System.out.println("+------------------------------------------------+");
        tampilkanMenuPengelola();

        System.out.print("  Nomor menu yang ingin diubah [1-" + jumlahMenu + "] : ");
        String inputNo = sc.nextLine().trim();

        if (!inputNo.matches("\\d+") || Integer.parseInt(inputNo) < 1 || Integer.parseInt(inputNo) > jumlahMenu) {
            System.out.println("  [!] Nomor tidak valid. Masukkan angka antara 1 dan " + jumlahMenu + ".");
            ubahHarga(sc);
            return;
        }

        int idx = Integer.parseInt(inputNo) - 1;  // konversi ke indeks array

        System.out.println("\n  Menu yang dipilih  : " + daftarMenu[idx].nama
                + "  (Rp " + formatRupiah(daftarMenu[idx].harga) + ")");
        System.out.print("  Harga baru (Rp)    : ");
        String inputHargaBaru = sc.nextLine().trim();

        if (!inputHargaBaru.matches("\\d+") || Integer.parseInt(inputHargaBaru) <= 0) {
            System.out.println("  [!] Harga tidak valid. Masukkan bilangan bulat positif.");
            ubahHarga(sc);
            return;
        }

        int hargaBaru = Integer.parseInt(inputHargaBaru);

        // Konfirmasi
        System.out.println("\n  Perubahan harga yang akan dilakukan:");
        System.out.printf("  Menu          : %s%n", daftarMenu[idx].nama);
        System.out.printf("  Harga lama    : Rp %s%n", formatRupiah(daftarMenu[idx].harga));
        System.out.printf("  Harga baru    : Rp %s%n", formatRupiah(hargaBaru));
        System.out.print("\n  Yakin ingin mengubah? (Ya / Tidak) : ");
        String konfirmasi = sc.nextLine().trim();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            daftarMenu[idx].harga = hargaBaru;
            System.out.printf("  [OK] Harga \"%s\" berhasil diubah menjadi Rp %s.%n",
                    daftarMenu[idx].nama, formatRupiah(hargaBaru));
        } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
            System.out.println("  [INFO] Perubahan harga dibatalkan.");
        } else {
            System.out.println("  [!] Input tidak valid. Ketik 'Ya' atau 'Tidak'.");
            konfirmasiUbahHarga(sc, idx, hargaBaru);
        }
    }

    /** Konfirmasi ulang ubah harga – REKURSIF */
    static void konfirmasiUbahHarga(Scanner sc, int idx, int hargaBaru) {
        System.out.print("  Yakin ingin mengubah? (Ya / Tidak) : ");
        String konfirmasi = sc.nextLine().trim();
        if (konfirmasi.equalsIgnoreCase("Ya")) {
            daftarMenu[idx].harga = hargaBaru;
            System.out.printf("  [OK] Harga \"%s\" berhasil diubah menjadi Rp %s.%n",
                    daftarMenu[idx].nama, formatRupiah(hargaBaru));
        } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
            System.out.println("  [INFO] Perubahan harga dibatalkan.");
        } else {
            System.out.println("  [!] Input tidak valid. Ketik 'Ya' atau 'Tidak'.");
            konfirmasiUbahHarga(sc, idx, hargaBaru);
        }
    }

    // ================================================================
    //  HAPUS MENU
    // ================================================================
    static void hapusMenu(Scanner sc) {
        System.out.println();
        System.out.println("+------------------------------------------------+");
        System.out.println("|                HAPUS MENU                      |");
        System.out.println("+------------------------------------------------+");

        if (jumlahMenu == 0) {
            System.out.println("  [INFO] Daftar menu kosong, tidak ada yang bisa dihapus.");
            return;
        }

        tampilkanMenuPengelola();

        System.out.print("  Nomor menu yang ingin dihapus [1-" + jumlahMenu + "] : ");
        String inputNo = sc.nextLine().trim();

        if (!inputNo.matches("\\d+") || Integer.parseInt(inputNo) < 1 || Integer.parseInt(inputNo) > jumlahMenu) {
            System.out.println("  [!] Nomor tidak valid. Masukkan angka antara 1 dan " + jumlahMenu + ".");
            hapusMenu(sc);
            return;
        }

        int idx = Integer.parseInt(inputNo) - 1;

        // Konfirmasi
        System.out.println("\n  Menu yang akan dihapus:");
        System.out.printf("  Nama      : %s%n", daftarMenu[idx].nama);
        System.out.printf("  Kategori  : %s%n", daftarMenu[idx].kategori);
        System.out.printf("  Harga     : Rp %s%n", formatRupiah(daftarMenu[idx].harga));
        System.out.print("\n  Yakin ingin menghapus? (Ya / Tidak) : ");
        String konfirmasi = sc.nextLine().trim();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            String namaHapus = daftarMenu[idx].nama;
            geserKiri(idx);          // geser elemen ke kiri (rekursif)
            jumlahMenu--;
            System.out.println("  [OK] Menu \"" + namaHapus + "\" berhasil dihapus.");
        } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
            System.out.println("  [INFO] Penghapusan menu dibatalkan.");
        } else {
            System.out.println("  [!] Input tidak valid. Ketik 'Ya' atau 'Tidak'.");
            konfirmasiHapus(sc, idx);
        }
    }

    /**
     * Geser elemen array ke kiri mulai dari posisi index – REKURSIF.
     * Dipakai untuk mengisi "lubang" setelah elemen dihapus.
     */
    static void geserKiri(int index) {
        if (index >= jumlahMenu - 1) {
            daftarMenu[index] = null;   // bersihkan slot terakhir
            return;
        }
        daftarMenu[index] = daftarMenu[index + 1];
        geserKiri(index + 1);
    }

    /** Konfirmasi ulang hapus menu – REKURSIF */
    static void konfirmasiHapus(Scanner sc, int idx) {
        System.out.print("  Yakin ingin menghapus? (Ya / Tidak) : ");
        String konfirmasi = sc.nextLine().trim();
        if (konfirmasi.equalsIgnoreCase("Ya")) {
            String namaHapus = daftarMenu[idx].nama;
            geserKiri(idx);
            jumlahMenu--;
            System.out.println("  [OK] Menu \"" + namaHapus + "\" berhasil dihapus.");
        } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
            System.out.println("  [INFO] Penghapusan menu dibatalkan.");
        } else {
            System.out.println("  [!] Input tidak valid. Ketik 'Ya' atau 'Tidak'.");
            konfirmasiHapus(sc, idx);
        }
    }

    // ================================================================
    //  MAIN  -  Titik masuk program
    // ================================================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        inisialisasiMenu();

        System.out.println("+================================================+");
        System.out.println("|  Selamat Datang di Restoran Nusantara Jaya!    |");
        System.out.println("+================================================+");

        menuUtama(sc);   // navigasi rekursif dimulai dari sini

        sc.close();
    }
}
