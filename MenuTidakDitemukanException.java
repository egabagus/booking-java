/**
 * ============================================================
 *  Custom Exception : MenuTidakDitemukanException
 * ============================================================
 *  Exception ini dilempar (throw) ketika pengguna mencoba
 *  mengakses item menu dengan nomor/nama yang tidak ada
 *  dalam daftar menu restoran.
 * ============================================================
 */
public class MenuTidakDitemukanException extends Exception {

    public MenuTidakDitemukanException(String pesan) {
        super(pesan);
    }
}
