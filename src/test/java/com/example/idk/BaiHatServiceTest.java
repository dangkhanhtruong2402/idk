package com.example.idk;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService service;
    @BeforeEach
    public void setUp(){
        service=new BaiHatService();
    }

    @Test
    public void Bien2_5(){
        BaiHat bh = new BaiHat("BH001", "Xe Lan Trong Dem", "Nhat Kim Anh", 2.5f, "BALAD");
        assertTrue(service.ThemBH(bh));
    }

    @Test
    public void Bien7_1(){
        BaiHat bh = new BaiHat("BH002", "Xe Lan Trong Dem", "Nhat Kim Anh", 7.1f, "BALAD");
        assertThrows(IllegalArgumentException.class,() -> service.ThemBH(bh));
    }

    @Test
    public void trong(){
        BaiHat bh = new BaiHat("", "Xe Lan Trong Dem", "Nhat Kim Anh", 2.5f, "BALAD");
        assertThrows(IllegalArgumentException.class,() -> service.ThemBH(bh));
    }
}