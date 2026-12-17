package com.example.idk;

public class KiemTraHocLuc {
    public String kiemTraHocLuc(int diem){
        if(diem < 1 || diem > 10){
            throw new IllegalArgumentException("diem nam trong khoang 1- 10");
        }
        if(diem >=8 ){
            return "Xuat sac";
        } else if (diem >= 6) {
            return "Gioi";
        } else if (diem >= 4) {
            return "TB";
        }else {
            return "Yeu";
        }
    }
}
