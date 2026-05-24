/**
 * Kelas Menu merepresentasikan item menu restoran.
 * Atribut: nama, harga, kategori ("Makanan" / "Minuman")
 */
public class Menu {
    String nama;
    int    harga;
    String kategori;

    public Menu(String nama, int harga, String kategori) {
        this.nama     = nama;
        this.harga    = harga;
        this.kategori = kategori;
    }
}
