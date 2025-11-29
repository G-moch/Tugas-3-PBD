import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.text.NumberFormat;
import java.util.Locale;

public class Main {

    private static Menu menu = new Menu();
    private static Scanner scanner = new Scanner(System.in);
    public static String formatRupiah(double angka) {
    Locale localeID = new Locale("id", "ID");
    NumberFormat format = NumberFormat.getInstance(localeID);
    return "Rp" + format.format(angka);
    }

    public static void main(String[] args) {
        try {
            FileHandler.muatMenu(menu);
        } catch (IOException e){
            System.err.println("Gagal memuat file menu awal: " + e.getMessage());
        }

        boolean running = true;
        while (running) {
            System.out.println("\n\n=============== MANAJEMEN RESTORAN ===============");
            System.out.println("1. Tambah item baru ke menu");
            System.out.println("2. Tampilkan menu restoran");
            System.out.println("3. Terima Pesanan Baru");
            System.out.println("4. Hapus item dari menu");
            System.out.println("5. Keluar (simpan menu)");
            System.out.println("==================================================");

            System.out.println("Pilih Menu (1-5): ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan){
                    case 1:
                        tambahItemMenu();
                        break;
                    case 2:
                        menu.tampilkanMenu();
                        break;
                    case 3:
                        prosesPesanan();
                        break;
                    case 4:
                        hapusItemMenu();
                        break;
                    case 5:
                        FileHandler.simpanMenu(menu.getDaftarMenu());
                        running = false;
                        System.out.println("Terima kasih ");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid, silahkan coba lagi");
                }
            } catch (InputMismatchException e){
                System.out.println(" Input harus berupa angka");
                scanner.nextLine();
            } catch (IOException e){
                System.err.println(" Error I/O saat simpan menu: " + e.getMessage());
            }
        }
    }

    private static void tambahItemMenu() {
        System.out.println("\n--- Tambah Item Menu ---");
        System.out.println("1. Makanan | 2. Minuman | 3. Diskon");
        System.out.print("Pilih jenis item: ");

        try {
            int jenis = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Masukan Nama: ");
            String nama = scanner.nextLine();

            if (jenis == 1 || jenis == 2){
                System.out.print("masukan harga (contoh 15.000): RP");
                double harga = scanner.nextDouble();
                scanner.nextLine();

                if(jenis == 1) {
                    System.out.print("masukan Jenis Makanan (contoh: Snack/Utama): ");
                    String jenisDetail = scanner.nextLine();
                    menu.tambahItem(new Makanan(nama, harga, jenisDetail));
                } else {
                    System.out.print("mauskan Jenis Minuman (contoh: Panas/Dingin): ");
                    String jenisDetail = scanner.nextLine();
                    menu.tambahItem(new Minuman(nama, harga, jenisDetail));
                }
            } else if (jenis == 3) {
                System.out.print("masukan besaran diskon (contoh: 10000): Rp");
                double dikon = scanner.nextDouble();
                scanner.nextLine();
                menu.tambahItem(new Diskon(nama, dikon));
            } else {
                System.out.println("Pilihan jenis item tidak valid.");
                return;
            }
            System.out.println(" Item '" + nama + " 'berhasil ditambah!");;
        } catch (InputMismatchException e){
            System.out.println(" input harga/diskon harus angka");
            scanner.next();
        }
    }

    private static void prosesPesanan() {
        Pesanan pesananBaru = new Pesanan();
        boolean selesai = false;

        if (menu.getDaftarMenu().isEmpty()){
            System.out.println("Menu Kosong, tidak bisa menerima pesanan");
            return;
        }

        while (!selesai){
            menu.tampilkanMenu();
            System.out.println(("\nMasukan Nomor Menu yang DIpesan (0 untuk Selesai Pesan): "));
            System.out.println("Pilihan: ");

            try {
                int nomorMenu = scanner.nextInt();
                scanner.nextLine();

                if(nomorMenu == 0){
                    selesai = true;
                } else if (nomorMenu > 0 && nomorMenu <= menu.getDaftarMenu().size()){
                    MenuItem itemTerpilih = menu.getDaftarMenu().get(nomorMenu - 1);
                    pesananBaru.tambahItemPesanan(itemTerpilih);
                    System.out.println(">> berhasil menbahkan " + itemTerpilih.getNama() + "ke pesanan.");
                } else {
                    System.out.println(" pilihan nomor menu tidak valid");
                }
            } catch (InputMismatchException e){
                System.out.println(" input harus berupa angka");
                scanner.nextInt();
            } catch (IndexOutOfBoundsException e){
                System.out.println(" terjadi kesalahan saat memproses pesanan: item tidak ditemukan.");
            }
        }

        if (!pesananBaru.getItemDipesan().isEmpty()){
            pesananBaru.tampilkanStruk();
            FileHandler.simpanStruk(pesananBaru);
        } else {
            System.out.println("Pesanan dibatalkan karena tidak ada item yang dipilih.");
        }
    }
    private static void hapusItemMenu(){
        if(menu.getDaftarMenu().isEmpty()){
            System.out.println("menu kosong, tidak ada yg bisa dihapus");
            return;
        }

        menu.tampilkanMenu();
        System.out.println("\n--- HAPUS ITEM DARI MENU ---");
        System.out.print("Masukan Nomor menu yg inngin dihapus: ");

        try {
            int nomor = scanner.nextInt();
            scanner.nextLine();

            int indexHapus = nomor -1;
            String namaItem = menu.getNamaItem(indexHapus);

            if(menu.hapusItem(indexHapus)){
                System.out.println(" item '" + namaItem + "' berhasil dihapus dari menu");
                System.out.println(" menu akan diperbarui setelah memilih opse kelur (simpan) ");
            } else {
                System.out.println(" gagal: nomor menu " + nomor + " tidak valid.");
            }
        } catch (InputMismatchException e){
            System.out.println(" input harus berupa angka");
            scanner.nextLine();
        }
    }
}