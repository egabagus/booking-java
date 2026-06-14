/**
 * ============================================================
 *  Kelas Diskon  (turunan dari MenuItem)
 * ============================================================
 *  Merepresentasikan promo / diskon yang dapat diterapkan
 *  pada total pesanan pelanggan.
 *
 *  INHERITANCE : Diskon mewarisi atribut nama, harga, kategori
 *                dari MenuItem (harga diset 0 karena diskon
 *                bukan item yang dibeli, melainkan potongan).
 *  POLYMORPHISM: method tampilMenu() menampilkan info diskon,
 *                berbeda dari Makanan & Minuman.
 * ============================================================
 */
public class Diskon extends MenuItem {

    // Atribut tambahan khusus Diskon (private -> Encapsulation)
    private double diskon;   // besar diskon dalam persen, contoh 10 = 10%

    /**
     * Constructor Diskon.
     * @param nama   nama / keterangan diskon
     * @param diskon besar diskon dalam persen
     */
    public Diskon(String nama, double diskon) {
        // harga diisi 0 karena Diskon bukan item yang dijual
        super(nama, 0, "Diskon");
        this.diskon = diskon;
    }

    public double getDiskon() {
        return diskon;
    }

    public void setDiskon(double diskon) {
        this.diskon = diskon;
    }

    /**
     * Implementasi tampilMenu() khusus untuk Diskon.
     */
    @Override
    public void tampilMenu() {
        System.out.printf("%-22s | Potongan %.0f%% dari subtotal pesanan%n",
                getNama(), diskon);
    }

    /**
     * Format baris untuk disimpan ke file teks.
     * Format: DISKON;nama;diskon
     */
    @Override
    public String toFileLine() {
        return "DISKON;" + getNama() + ";" + diskon;
    }
}
