package com.example.idk;

public class SinhVIen {
    private String ma;
    private String ten;
    private int tuoi;
    private float diemTB;
    private int hocKy;
    private String chuyenNganh;

    public SinhVIen(String ma, String ten, int tuoi, float diemTB, int hocKy, String chuyenNganh) {
        this.ma = ma;
        this.ten = ten;
        this.tuoi = tuoi;
        this.diemTB = diemTB;
        this.hocKy = hocKy;
        this.chuyenNganh = chuyenNganh;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public float getDiemTB() {
        return diemTB;
    }

    public void setDiemTB(float diemTB) {
        this.diemTB = diemTB;
    }

    public int getHocKy() {
        return hocKy;
    }

    public void setHocKy(int hocKy) {
        this.hocKy = hocKy;
    }

    public String getChuyenNganh() {
        return chuyenNganh;
    }

    public void setChuyenNganh(String chuyenNganh) {
        this.chuyenNganh = chuyenNganh;
    }
}
