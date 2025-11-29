public class Minuman extends MenuItem {
    private String jenisMinuman;

    public Minuman(String nama, double harga, String jenisMinuman){
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    public void tampilMenu(){
        String hargaFormatted = Main.formatRupiah(harga);
        System.out.println("Minuman: " + nama + " | Harga: " + hargaFormatted + " | Jenis: " + jenisMinuman);
    }
    public String getJenisMinuman(){
        return jenisMinuman;
    }
}
