import model.Manager;
import model.Staff;
import generic.Repository;

public class Main {
    public static void main(String[] args) {
        Repository<Manager> managerRepo = new Repository<>();
        managerRepo.tambah(new Manager("Nurul", 8_000_000));
        managerRepo.tampilkanSemua();

        Repository<Staff> staffRepo = new Repository<>();
        staffRepo.tambah(new Staff("Sigit", 4_500_000));
        staffRepo.tampilkanSemua();
    }
}