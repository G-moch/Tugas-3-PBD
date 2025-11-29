import java.util.ArrayList;
import java.util.List;

public class Pesanan {

    private List<MenuItem> itemDipesan;
    private double totalBiaya;

    public Pesanan() {
        this.itemDipesan = new ArrayList<>();
        this.totalBiaya = 0.0;
    }

    public void tambahItemPesanan(MenuItem item){
        this.itemDipesan.add(item);
        if(!(item instanceof Diskon)){
            totalBiaya += item.getHarga();
        }
    }

    public double hitungTotalBiaya(){
        double diskonTotal = 0.0;

        for(MenuItem item : itemDipesan){
            if(item instanceof Diskon){
                Diskon diskon = (Diskon) item;
                diskonTotal += diskon.getBesarDiskon();
            }
        }

        double biayaAkhir = totalBiaya - diskonTotal;
        return Math.max(0, biayaAkhir);
    }

    public void tampilkanStruk(){
        if(itemDipesan.isEmpty()){
            System.out.println("Pesanan Masih Kosong");
            return;
        }

        System.out.println("\n===== Struk Pesanan =====");
        double subTotal = 0.0;
        double totalDsikon = 0.0;

        for(MenuItem item : itemDipesan){
            if(item instanceof Diskon){
                double diskon = ((Diskon) item).getBesarDiskon();
                String diskonFormatted = Main.formatRupiah(diskon);
                System.out.printf("- Diskon: %s (-%s)\n", item.getNama(), diskonFormatted);
                totalDsikon += diskon;
            } else{
                String hargaFormatted = Main.formatRupiah(item.getHarga());
                System.out.printf("- %s (%s): %s\n", item.getKategori(), item.getNama(), hargaFormatted);
                subTotal += item.getHarga();
            }
        }

        double totalAkhir = subTotal - totalDsikon;
        String subTotalFormatted = Main.formatRupiah(subTotal);
        String totalDiskonFormatted = Main.formatRupiah(totalDsikon);
        String totalAkhirFormatted = Main.formatRupiah(totalAkhir);

        System.out.println("-------------------------");
        System.out.printf("SUBTOTAL: %s\n", subTotalFormatted);
        System.out.printf("TOTAL DISKON: -%s\n", totalDiskonFormatted);
        System.out.printf("TOTAL BAYAR: %s\n", totalAkhirFormatted);
        System.out.println("=========================\n");
    }

    public List<MenuItem> getItemDipesan(){
        return itemDipesan;
    }

}