package generic;

import java.util.ArrayList;
import model.Pegawai;
import java.text.NumberFormat;

public class Repository<T extends Pegawai> {
    private ArrayList<T> data = new ArrayList<>();

    public void tambah(T item) {
        data.add(item);
    }

 public void tampilkanSemua() {
    NumberFormat formatter = NumberFormat.getInstance();
    for (T item : data) {
        System.out.println(item.getNama() + " - Gaji: " + formatter.format(item.hitungGaji()));
         }
    }
}