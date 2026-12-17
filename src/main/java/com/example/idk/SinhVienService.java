package com.example.idk;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVIen> dsSV = new ArrayList<>();

    public void themSV(SinhVIen sv){dsSV.add(sv);}

    public boolean suaSV(SinhVIen svNew){
        if(svNew == null){
            throw new IllegalArgumentException("Sinh vien ko dc de trong");
        }

        if(svNew.getMa() == null || svNew.getMa().trim().isEmpty() ||
                svNew.getTen() == null || svNew.getTen().trim().isEmpty() ||
                svNew.getChuyenNganh() == null || svNew.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("cac truong ko dc de trong");
        }

        if(svNew.getDiemTB() < 0.0f || svNew.getDiemTB() > 10.0f){
            throw new IllegalArgumentException("Diem nam trong khoang 0-10");
        }

        for(SinhVIen sv : dsSV){
            if(sv.getMa().equals(svNew.getMa())){
                sv.setTen(svNew.getTen());
                sv.setTuoi(svNew.getTuoi());
                sv.setDiemTB(svNew.getDiemTB());
                sv.setHocKy(svNew.getHocKy());
                sv.setChuyenNganh(svNew.getChuyenNganh());
                return true;
            }
        }
        throw new IllegalArgumentException("ko tim thay ma sv " + svNew.getMa());
    }
}
