package com.example.idk;

public class SanPham {
    private String ma;
    private String ten;
    private int namBH;
    private float gia;
    private int soLuong;
    private String doanhMuc;

    public SanPham(String ma, String ten, int namBH, float gia, int soLuong, String doanhMuc) {
        this.ma = ma;
        this.ten = ten;
        this.namBH = namBH;
        this.gia = gia;
        this.soLuong = soLuong;
        this.doanhMuc = doanhMuc;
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

    public int getNamBH() {
        return namBH;
    }

    public void setNamBH(int namBH) {
        this.namBH = namBH;
    }

    public float getGia() {
        return gia;
    }

    public void setGia(float gia) {
        this.gia = gia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public String getDoanhMuc() {
        return doanhMuc;
    }

    public void setDoanhMuc(String doanhMuc) {
        this.doanhMuc = doanhMuc;
    }
}
