package com.example.idk;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    private SinhVienService service;
    @BeforeEach
    public void setUp(){
        service = new SinhVienService();
        service.themSV(new SinhVIen("SV001", "Khanh", 9, 9, 5, "CNTT"));
    }

    //ko nho
    @Test
    public void tuongDuong(){
        SinhVIen svNew = new SinhVIen("SV001", "Khanh", 10, 9, 6, "CNTT");
        assertTrue(service.suaSV(svNew));
    }

    @Test
    public void bien0(){
        SinhVIen svNew = new SinhVIen("SV001", "Khanh", 10, 9, 6, "CNTT");
        assertTrue(service.suaSV(svNew));
    }

    @Test
    public void bien11(){
        SinhVIen svNew = new SinhVIen("SV001", "Khanh", 10, 11, 6, "CNTT");
        assertThrows(IllegalArgumentException.class,()->service.suaSV(svNew));
    }

    @Test
    public void trong(){
        SinhVIen svNew = new SinhVIen("", "Khanh", 10, 11, 6, "CNTT");
        assertThrows(IllegalArgumentException.class,()->service.suaSV(svNew));
    }

}