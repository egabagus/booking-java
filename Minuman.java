/**
 * ============================================================
 *  Kelas Minuman  (turunan dari MenuItem)
 * ============================================================
 *  Menambahkan atribut khusus 'jenisMinuman'
 *  (contoh: "Dingin", "Hangat", "Jus")
 *
 *  INHERITANCE : Minuman mewarisi atribut nama, harga, kategori
 *                serta getter/setter dari MenuItem.
 *  POLYMORPHISM: method tampilMenu() diimplementasikan secara
 *                berbeda dari Makanan & Diskon.
 * ============================================================
 */
public class Minuman extends MenuItem {

    // Atribut tambahan khusus Minuman (private -> Encapsulation)
    private String jenisMinuman;

    /**
     * Constructor Minuman.
     * @param nama         nama minuman
     * @param harga        harga minuman
     * @param jenisMinuman jenis minuman (Dingin / Hangat / Jus, dst)
     */
    public Minuman(String nama, double harga, String jenisMinuman) {
        // Memanggil constructor superclass (MenuItem) -> kategori = "Minuman"
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() {
        return jenisMinuman;
    }

    public void setJenisMinuman(String jenisMinuman) {
        this.jenisMinuman = jenisMinuman;
    }

    /**
     * Implementasi tampilMenu() khusus untuk Minuman.
     */
    @Override
    public void tampilMenu() {
        System.out.printf("%-22s | Jenis: %-14s | Rp %s%n",
                getNama(), jenisMinuman, Main.formatRupiah(getHarga()));
    }

    /**
     * Format baris untuk disimpan ke file teks.
     * Format: MINUMAN;nama;harga;jenisMinuman
     */
    @Override
    public String toFileLine() {
        return "MINUMAN;" + getNama() + ";" + getHarga() + ";" + jenisMinuman;
    }
}
