import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class testCalc {
    @Test
    void test(){
        System.out.println("Uji coba kelas uji");
    }

    @ParameterizedTest
    @CsvSource({
            "2,3,5",
            "4,5,9",
            "10,20,30",
            "67,89,156",
            "1,1,2"
    })
    void testTambah(int a, int b, int expected) {
        calc kalkulator = new calc();
        kalkulator.setNumber1(a);
        kalkulator.setNumber2(b);
        assertEquals(expected, kalkulator.penjumlahan(), "Hasil penjumlahan salah");
    }
}
