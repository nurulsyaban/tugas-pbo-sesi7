package model;

public class Staff extends Pegawai {
    public Staff(String nama, double gajiPokok) {
        super(nama, gajiPokok);
    }

    @Override
    public double hitungGaji() {
        return getGajiPokok();
    }
}