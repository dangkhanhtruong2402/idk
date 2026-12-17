package com.example.idk;

public class KiemTraTuoi {
    public boolean kiemTraTuoi(int tuoi){
        if(tuoi < 18 || tuoi > 60){
            throw new IllegalArgumentException("tuoi nam trg khoang 18-60");
        }
        return true;
    }
}
