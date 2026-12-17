import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoLeTest {
    private TinhTongSoLe TinhTong;
    @BeforeEach
    public void setUp(){
        TinhTong = new TinhTongSoLe();
    }

    @Test
    public void Bien1(){
        int thucTe = TinhTong.tinhTong(1,500);
        int mongMuon = 62500;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void Bien0(){
        assertThrows(IllegalArgumentException.class,() -> TinhTong.tinhTong(0,0));
    }
}