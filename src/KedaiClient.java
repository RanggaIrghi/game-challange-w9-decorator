//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class KedaiClient {
    public static void main(String[] args) {
        Minuman pesanan = new GulaAren( new Susu( new KopiHitam() ));
        System.out.println(pesanan.getDeskripsi());
        System.out.println(pesanan.getHarga());
    }
}