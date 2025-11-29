public class Diskon extends MenuItem{
    private double besarDiskon;

    public Diskon(String nama, double besarDiskon){
        super(nama, 0, "Diskon");
        this.besarDiskon = besarDiskon;
    }

    @Override
    public void tampilMenu(){
        String diskonFromatted = Main.formatRupiah(besarDiskon);
        System.out.println("Promo: " + nama + " | Potongan: " + diskonFromatted);
    }

    public double getBesarDiskon(){
        return besarDiskon;
    }
}