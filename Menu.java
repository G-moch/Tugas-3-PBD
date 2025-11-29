import java.util.ArrayList;
import java.util.List;

public class Menu {

    private List<MenuItem> daftarMenu;

    public Menu(){
        this.daftarMenu = new ArrayList<>();
    }
    public void tambahItem(MenuItem item){
        this.daftarMenu.add(item);
    }

    public void tampilkanMenu(){
        if (daftarMenu.isEmpty()){
            System.out.println("menu masih kosong.");
            return;
        }

        System.out.println("\n===== Daftar Menu Restoran =====");
        int index = 1;
        for (MenuItem item : daftarMenu){
            System.out.print(index + ".");
            item.tampilMenu();
            index++;
        }
        System.out.println("==============================\n");
    }

    public List<MenuItem> getDaftarMenu(){
        return daftarMenu;
    }

    public String getNamaItem(int index){
        if(index >=0 && index < daftarMenu.size()){
            return daftarMenu.get(index).getNama();
        }
        return null;
    }

    public boolean hapusItem(int index){
        if(index >= 0 && index < daftarMenu.size()){
            daftarMenu.remove(index);
            return true;
        }
        return false;
    }
}