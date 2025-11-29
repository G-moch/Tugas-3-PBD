// File: Makanan.java
public class Makanan extends MenuItem {
    private String jenisMakanan;

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan"); // Mengisi kategori otomatis
        this.jenisMakanan = jenisMakanan;
    }

    @Override
    public void tampilMenu() {
        String hargaFormatted = Main.formatRupiah(harga);
        System.out.println("Makanan: " + nama + " | Harga: " + hargaFormatted + " | Jenis: " + jenisMakanan);
    }
    
    public String getJenisMakanan() {
        return jenisMakanan;
    }
}