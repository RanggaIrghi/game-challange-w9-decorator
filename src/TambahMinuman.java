public class TambahMinuman implements Minuman {
    protected Minuman minuman;

    public TambahMinuman(Minuman minuman) {
        this.minuman = minuman;
    }

    @Override
    public String getDeskripsi() {
        return minuman.getDeskripsi();
    }

    @Override
    public int getHarga() {
        return minuman.getHarga();
    }
}
