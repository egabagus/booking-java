/**
 * ============================================================
 *  Kelas ItemPesanan
 * ============================================================
 *  Merepresentasikan SATU baris pesanan: sebuah MenuItem yang
 *  dipesan beserta jumlahnya. Digunakan sebagai elemen ArrayList
 *  di dalam kelas Pesanan.
 * ============================================================
 */
public class ItemPesanan {

    // Atribut private -> Encapsulation
    private MenuItem menuItem;
    private int jumlah;

    public ItemPesanan(MenuItem menuItem, int jumlah) {
        this.menuItem = menuItem;
        this.jumlah   = jumlah;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    /**
     * Menghitung subtotal = harga item x jumlah.
     */
    public double getSubtotal() {
        return menuItem.getHarga() * jumlah;
    }
}
