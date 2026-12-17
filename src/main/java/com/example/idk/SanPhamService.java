package com.example.idk;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> dsSP = new ArrayList<>();
    public boolean ThemSP(SanPham sp){
        if(sp == null){
            throw new IllegalArgumentException("San pham ko dc de trong");
        }

        if(sp.getMa() == null || sp.getMa().trim().isEmpty() ||
        sp.getTen() == null || sp.getTen().trim().isEmpty() ||
        sp.getDoanhMuc() == null || sp.getDoanhMuc().trim().isEmpty()){
            throw new IllegalArgumentException("cac truong ko dc de trong");
        }

        if(sp.getSoLuong() < 1 || sp.getSoLuong() > 200){
            throw new IllegalArgumentException("soluong nam trong khoang 1-200");
        }


        //chx nho doan n
        for(SanPham item : dsSP){
            if(item.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("ma bi trung " + sp.getMa());
            }
        }
        dsSP.add(sp);
        return true;
    }
}
