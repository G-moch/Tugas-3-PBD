import java.io.*;
import java.util.List;

public class FileHandler {

    private static final String MENU_FILE = "menu_data.txt";
    private static final String STRUK_DIR = "struk_pesanan/";

    //Operasi Menu
    public static void simpanMenu(List<MenuItem> daftarMenu) throws IOException{
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(MENU_FILE))){
            for(MenuItem item : daftarMenu){
                String line = "";

                if(item instanceof Makanan){
                    Makanan m = (Makanan) item;
                    line = "Makanan," + m.getNama() + "," + m.getHarga() + "," + m.getJenisMakanan();
                } else if(item instanceof Minuman){
                    Minuman n = (Minuman) item;
                    line = "Minuman," + n.getNama() + "," + n.getHarga() + "," + n.getJenisMinuman();
                } else if (item instanceof Diskon){
                    Diskon d = (Diskon) item;
                    line = "Diskon," + d.getNama() + "," + d.getBesarDiskon();
                }

                if(!line.isEmpty()){
                    writer.write(line);
                    writer.newLine();
                }
            }
            System.out.println(" Data Menu Berhasil Disimpan ke " + MENU_FILE);
        }
    } 

    public static void muatMenu(Menu menu) throws IOException{
        File file = new File(MENU_FILE);
        if(!file.exists()){
            System.out.println(" File menu_data.txt tidak ditemukan. Memulai dengan menu kosong.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while((line = reader.readLine()) !=null){
                String[] parts = line.split(",");
                if (parts.length <3) continue;

                String kategori = parts[0].trim();
                String nama = parts[1].trim();

                try {
                    if(kategori.equals("Makanan") && parts.length == 4){
                        double harga = Double.parseDouble(parts[2].trim());
                        String jenis = parts[3].trim();
                        menu.tambahItem(new Makanan(nama, harga, jenis));
                    } else if(kategori.equals("Minuman") && parts.length == 4){
                        double harga = Double.parseDouble(parts[2].trim());
                        String jenis = parts[3].trim();
                        menu.tambahItem(new Minuman(nama, harga, jenis));
                    } else if(kategori.equals("Diskon") && parts.length == 3){
                        double diskon = Double.parseDouble(parts[2].trim());
                        menu.tambahItem(new Diskon(nama, diskon));
                    }
                } catch (NumberFormatException e){
                    System.err.println("ERROR: Gagal membaca harga/diskon pada baris: " + line);
                }
            }
            System.out.println(" Data menu berhasil dimuat dari " + MENU_FILE);
        }
    }

    //operasi struk
    public static void simpanStruk(Pesanan pesanan){
        File directory = new File(STRUK_DIR);
        if(!directory.exists()){
            directory.mkdirs();
        }

        String timeStamp = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
        String fileName = STRUK_DIR + "struk_" + timeStamp + ".txt";

        try(PrintWriter writer = new PrintWriter(new FileWriter(fileName))){
            writer.println("========== Struk Restoran ==========");
            double subTotal = 0.0;

            for (MenuItem item : pesanan.getItemDipesan()){
                if (item instanceof Diskon){
                    writer.printf("- DISKON: %s (-Rp%.2f)\n", item.getNama(), ((Diskon) item).getBesarDiskon());
                } else {
                    writer.printf("- %s: Rp%.2f\n", item.getNama(), item.getHarga());
                    subTotal += item.getHarga();
                }
            }

            double totalAkhir = pesanan.hitungTotalBiaya();

            writer.println("------------------------------------");
            writer.printf("SUBTOTAL: Rp%.2f\n", subTotal);
            writer.printf("TOTAL BAYAR: Rp%.2f\n", totalAkhir);
            writer.println("====================================");

            System.out.println(" Struk berhasil disimpan ke: " + fileName);
        } catch (IOException e){
            System.err.println(" ERROR: Gagal Menyimpan struk ke file: " + e.getMessage());
        }
    }
}