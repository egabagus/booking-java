/**
 * ============================================================
 *  Kelas Makanan  (turunan dari MenuItem)
 * ============================================================
 *  Menambahkan atribut khusus 'jenisMakanan'
 *  (contoh: "Makanan Berat", "Cemilan", "Penutup")
 *
 *  INHERITANCE : Makanan mewarisi atribut nama, harga, kategori
 *                serta getter/setter dari MenuItem.
 *  POLYMORPHISM: method tampilMenu() diimplementasikan secara
 *                berbeda dari Minuman & Diskon.
 * ============================================================
 */
public class Makanan extends MenuItem {

    // Atribut tambahan khusus Makanan (private -> Encapsulation)
    private String jenisMakanan;

    /**
     * Constructor Makanan.
     * @param nama         nama makanan
     * @param harga        harga makanan
     * @param jenisMakanan jenis makanan (Berat / Ringan / Penutup, dst)
     */
    public Makanan(String nama, double harga, String jenisMakanan) {
        // Memanggil constructor superclass (MenuItem) -> kategori = "Makanan"
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    public void setJenisMakanan(String jenisMakanan) {
        this.jenisMakanan = jenisMakanan;
    }

    /**
     * Implementasi tampilMenu() khusus untuk Makanan.
     */
    @Override
    public void tampilMenu() {
        System.out.printf("%-22s | Jenis: %-14s | Rp %s%n",
                getNama(), jenisMakanan, Main.formatRupiah(getHarga()));
    }

    /**
     * Format baris untuk disimpan ke file teks.
     * Format: MAKANAN;nama;harga;jenisMakanan
     */
    @Override
    public String toFileLine() {
        return "MAKANAN;" + getNama() + ";" + getHarga() + ";" + jenisMakanan;
    }
}
