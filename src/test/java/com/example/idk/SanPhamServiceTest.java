package com.example.idk;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService service;
    @BeforeEach
    public void setUp(){
        service = new SanPhamService();
    }

    @Test
    public void Bien1(){
        SanPham sp = new SanPham("SP001", "CUM", 9, 100.0f, 1, "CCC");
        assertTrue(service.ThemSP(sp));
    }

    @Test
    public void Bien0(){
        SanPham sp = new SanPham("SP001", "CUM", 9, 100.0f, 0, "CCC");
        assertThrows(IllegalArgumentException.class,() -> service.ThemSP(sp));
    }

    @Test
    public void trung(){
        SanPham sp1 = new SanPham("SP001", "CUM", 9, 100.0f, 1, "CCC");
        assertTrue(service.ThemSP(sp1));
        SanPham sp2 = new SanPham("SP001", "CUM", 10, 100.0f, 5, "CCC");
        assertThrows(IllegalArgumentException.class,() -> service.ThemSP(sp2));
    }
}