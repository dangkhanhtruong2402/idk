package com.example.idk;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraHocLucTest {
    private KiemTraHocLuc kiemTra;
    @BeforeEach
    public void setUp(){
        kiemTra = new KiemTraHocLuc();
    }

    @Test
    public void Bien8(){
        assertEquals("Xuat sac", kiemTra.kiemTraHocLuc(8));
    }

    @Test
    public void Bien11(){
        assertThrows(IllegalArgumentException.class,()->kiemTra.kiemTraHocLuc(11));
    }
}