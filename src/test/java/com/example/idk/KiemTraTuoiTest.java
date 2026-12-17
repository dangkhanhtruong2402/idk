package com.example.idk;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraTuoiTest {
    private KiemTraTuoi kiemTra;
    @BeforeEach
    public void setUp(){
        kiemTra = new KiemTraTuoi();
    }

    @Test
    public void Bien18(){
        assertTrue(kiemTra.kiemTraTuoi(18));
    }

    @Test
    public void Bien61(){
        assertThrows(IllegalArgumentException.class,()->kiemTra.kiemTraTuoi(61));
    }
}