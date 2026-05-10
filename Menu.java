/**
 * Kelas Menu merepresentasikan item menu restoran
 * Memiliki atribut nama, harga, dan kategori
 */
public class Menu {
    String nama;
    int harga;
    String kategori; // "Makanan" atau "Minuman"

    /**
     * Constructor untuk membuat objek Menu
     * @param nama     Nama menu
     * @param harga    Harga menu dalam rupiah
     * @param kategori Kategori menu ("Makanan" / "Minuman")
     */
    public Menu(String nama, int harga, String kategori) {
        this.nama     = nama;
        this.harga    = harga;
        this.kategori = kategori;
    }
}
