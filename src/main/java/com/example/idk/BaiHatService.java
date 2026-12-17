package com.example.idk;

import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> dsBH =new ArrayList<>();

    public boolean ThemBH(BaiHat bh){
        if(bh == null){
            throw new IllegalArgumentException("Bai hat ko dc de trong");
        }

        if(bh.getMa() == null || bh.getMa().trim().isEmpty() ||
                bh.getTen() == null || bh.getTen().trim().isEmpty() ||
                bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty() ||
                bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty()){
            throw new IllegalArgumentException("Cac truong ko dc de trong");
        }

        if(bh.getThoiLuong() < 2.5f || bh.getThoiLuong() > 7.0f){
            throw new IllegalArgumentException("thoi luong nam trg khoang 2.5 - 7");
        }
        dsBH.add(bh);
        return true;
    }
}
