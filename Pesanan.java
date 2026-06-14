import java.util.ArrayList;

/**
 * ============================================================
 *  Kelas Pesanan
 * ============================================================
 *  Mencatat seluruh item yang dipesan pelanggan dalam satu
 *  transaksi, beserta diskon (jika ada) yang ingin diterapkan.
 *
 *  Perhitungan biaya:
 *    Subtotal           = total (harga x jumlah) seluruh item
 *    Potongan Diskon    = subtotal x (persen diskon / 100)  [jika ada]
 *    Pajak (10%)        = (subtotal - potongan diskon) x 10%
 *    Biaya Layanan      = Rp 20.000 (tetap)
 *    TOTAL AKHIR        = (subtotal - potongan diskon)
 *                         + pajak + biaya layanan
 * ============================================================
 */
public class Pesanan {

    // Atribut private -> Encapsulation
    private ArrayList<ItemPesanan> daftarPesanan;
    private Diskon diskonDigunakan;     // bisa null jika tidak memakai diskon

    private static final double PERSEN_PAJAK   = 0.10;
    private static final double BIAYA_LAYANAN  = 20000;

    public Pesanan() {
        daftarPesanan   = new ArrayList<>();
        diskonDigunakan = null;
    }

    public ArrayList<ItemPesanan> getDaftarPesanan() {
        return daftarPesanan;
    }

    public void tambahItemPesanan(ItemPesanan item) {
        daftarPesanan.add(item);
    }

    public boolean isKosong() {
        return daftarPesanan.isEmpty();
    }

    public Diskon getDiskonDigunakan() {
        return diskonDigunakan;
    }

    public void setDiskonDigunakan(Diskon diskonDigunakan) {
        this.diskonDigunakan = diskonDigunakan;
    }

    /** Subtotal = jumlah seluruh (harga x jumlah) item pesanan */
    public double getSubtotal() {
        double total = 0;
        for (ItemPesanan ip : daftarPesanan) {
            total += ip.getSubtotal();
        }
        return total;
    }

    /** Potongan dari diskon yang dipilih (0 jika tidak ada diskon) */
    public double getPotonganDiskon() {
        if (diskonDigunakan == null) return 0;
        return getSubtotal() * (diskonDigunakan.getDiskon() / 100.0);
    }

    /** Subtotal setelah dipotong diskon */
    public double getSubtotalSetelahDiskon() {
        return getSubtotal() - getPotonganDiskon();
    }

    /** Pajak 10% dihitung dari subtotal setelah diskon */
    public double getPajak() {
        return getSubtotalSetelahDiskon() * PERSEN_PAJAK;
    }

    public double getBiayaLayanan() {
        return BIAYA_LAYANAN;
    }

    /** Total akhir yang harus dibayar pelanggan */
    public double getTotalAkhir() {
        return getSubtotalSetelahDiskon() + getPajak() + getBiayaLayanan();
    }
}
