import java.util.ArrayList;
import java.util.ArrayDeque;

public class CollectionDemo {
    public static void main(String[] args) {
        ArrayList<String> daftarMahasiswa = new ArrayList<>();
        daftarMahasiswa.add("Nurul");
        daftarMahasiswa.add("Sigit");
        daftarMahasiswa.add("Atma");
        daftarMahasiswa.remove("Ikbal");

        System.out.println("=== ArrayList ===");
        for (String nama : daftarMahasiswa) {
            System.out.println(nama);
        }

        ArrayDeque<Integer> antrean = new ArrayDeque<>();
        antrean.addFirst(1);
        antrean.addLast(2);
        antrean.addLast(3);
        antrean.removeFirst();

        System.out.println("=== ArrayDeque ===");
        for (Integer nilai : antrean) {
            System.out.println(nilai);
        }
    }
}