package model;

public abstract class Pegawai {
    private String nama;
    private double gajiPokok;

    public Pegawai(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public String getNama() { return nama; }
    public double getGajiPokok() { return gajiPokok; }

    public abstract double hitungGaji();
}