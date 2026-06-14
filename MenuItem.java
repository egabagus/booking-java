/**
 * ============================================================
 *  Kelas Abstrak MenuItem
 * ============================================================
 *  Merupakan kelas dasar (superclass) untuk seluruh item menu
 *  di restoran (Makanan, Minuman, Diskon).
 *
 *  Konsep OOP yang diterapkan:
 *   - ABSTRACTION  : kelas ini abstract, tidak bisa di-instantiate
 *                     langsung dan memiliki method abstrak tampilMenu()
 *   - ENCAPSULATION: semua atribut bersifat private, diakses lewat
 *                     getter & setter
 * ============================================================
 */
public abstract class MenuItem {

    // ----- Atribut (private -> Encapsulation) -----
    private String nama;
    private double harga;
    private String kategori;

    /**
     * Constructor MenuItem.
     * @param nama     nama item menu
     * @param harga    harga item menu
     * @param kategori kategori item ("Makanan" / "Minuman" / "Diskon")
     */
    public MenuItem(String nama, double harga, String kategori) {
        this.nama     = nama;
        this.harga    = harga;
        this.kategori = kategori;
    }

    // ----- Getter & Setter -----
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    /**
     * Method abstrak untuk menampilkan informasi item menu.
     * Setiap subclass WAJIB mengimplementasikan sendiri
     * (POLYMORPHISM - setiap subclass punya tampilan berbeda).
     */
    public abstract void tampilMenu();

    /**
     * Method abstrak untuk mengubah data item menjadi satu baris teks
     * yang siap disimpan ke file (digunakan untuk operasi file I/O).
     */
    public abstract String toFileLine();
}
