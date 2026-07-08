package model;

public class Manager extends Pegawai {
    public Manager(String nama, double gajiPokok) {
        super(nama, gajiPokok);
    }

    @Override
    public double hitungGaji() {
        return getGajiPokok() + 2_000_000;
    }
}