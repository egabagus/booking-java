import java.util.ArrayList;
import java.io.*;

/**
 * ============================================================
 *  Kelas Menu
 * ============================================================
 *  Mengelola seluruh item menu restoran (Makanan, Minuman, Diskon)
 *  dalam sebuah ArrayList<MenuItem>.
 *
 *  Fitur utama:
 *   - Tambah item
 *   - Cari item berdasarkan nomor urut (melempar
 *     MenuTidakDitemukanException jika tidak valid)
 *   - Tampilkan menu (dikelompokkan per kategori, memakai LOOP)
 *   - Simpan / muat daftar menu dari file teks (operasi I/O)
 * ============================================================
 */
public class Menu {

    // Atribut private -> Encapsulation
    private ArrayList<MenuItem> daftarMenu;

    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    public int getJumlahItem() {
        return daftarMenu.size();
    }

    /**
     * Menambahkan item menu baru ke dalam ArrayList.
     */
    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
    }

    /**
     * Mencari item menu berdasarkan nomor urut tampilan (mulai dari 1).
     * Melempar MenuTidakDitemukanException jika nomor di luar rentang.
     */
    public MenuItem cariItem(int nomor) throws MenuTidakDitemukanException {
        if (nomor < 1 || nomor > daftarMenu.size()) {
            throw new MenuTidakDitemukanException(
                    "Item menu dengan nomor " + nomor + " tidak ditemukan dalam daftar menu!");
        }
        return daftarMenu.get(nomor - 1);
    }

    /**
     * Menampilkan seluruh menu, dikelompokkan berdasarkan kategori.
     * Nomor yang ditampilkan = (index + 1) pada ArrayList, sehingga
     * konsisten dengan method cariItem(nomor).
     * Menggunakan struktur PERULANGAN (for).
     */
    public void tampilkanMenu() {
        System.out.println("==================== MAKANAN ====================");
        boolean adaMakanan = false;
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i) instanceof Makanan) {
                System.out.print((i + 1) + ". ");
                daftarMenu.get(i).tampilMenu();   // polymorphism
                adaMakanan = true;
            }
        }
        if (!adaMakanan) System.out.println("(belum ada menu makanan)");

        System.out.println("==================== MINUMAN ====================");
        boolean adaMinuman = false;
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i) instanceof Minuman) {
                System.out.print((i + 1) + ". ");
                daftarMenu.get(i).tampilMenu();   // polymorphism
                adaMinuman = true;
            }
        }
        if (!adaMinuman) System.out.println("(belum ada menu minuman)");

        System.out.println("================= DISKON / PROMO ================");
        boolean adaDiskon = false;
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i) instanceof Diskon) {
                System.out.print((i + 1) + ". ");
                daftarMenu.get(i).tampilMenu();   // polymorphism
                adaDiskon = true;
            }
        }
        if (!adaDiskon) System.out.println("(belum ada diskon/promo)");
        System.out.println("==================================================");
    }

    /**
     * Menyimpan seluruh daftar menu ke file teks.
     * Setiap baris merepresentasikan satu MenuItem (lihat toFileLine()).
     */
    public void simpanKeFile(String namaFile) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile));
        for (MenuItem item : daftarMenu) {
            bw.write(item.toFileLine());
            bw.newLine();
        }
        bw.close();
    }

    /**
     * Memuat daftar menu dari file teks. Daftar menu lama akan
     * dikosongkan lebih dahulu, lalu diisi ulang dari isi file.
     * Format tiap baris: TIPE;nama;harga;[atribut tambahan]
     */
    public void muatDariFile(String namaFile) throws IOException {
        ArrayList<MenuItem> hasil = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(namaFile));
        String baris;

        while ((baris = br.readLine()) != null) {
            baris = baris.trim();
            if (baris.isEmpty()) continue;

            String[] bagian = baris.split(";");
            String tipe = bagian[0];

            if (tipe.equals("MAKANAN")) {
                String nama   = bagian[1];
                double harga  = Double.parseDouble(bagian[2]);
                String jenis  = bagian[3];
                hasil.add(new Makanan(nama, harga, jenis));

            } else if (tipe.equals("MINUMAN")) {
                String nama   = bagian[1];
                double harga  = Double.parseDouble(bagian[2]);
                String jenis  = bagian[3];
                hasil.add(new Minuman(nama, harga, jenis));

            } else if (tipe.equals("DISKON")) {
                String nama  = bagian[1];
                double diskon = Double.parseDouble(bagian[2]);
                hasil.add(new Diskon(nama, diskon));
            }
            // baris dengan tipe tidak dikenal akan diabaikan
        }
        br.close();

        daftarMenu = hasil;
    }
}
