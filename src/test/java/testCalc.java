import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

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
        calc kalkulator = new calc(a,b);
        assertEquals(expected, kalkulator.tambah(), "Hasil penjumlahan salah");
    }

    @ParameterizedTest
    @CsvSource(value = {
            "2:3:5",
            "4:5:9",
            "10:20:30",
            "67:89:156",
            "1:1:2"
    }, delimiter = ':')
    void testTambahDelimiterColon(int a, int b, int expected) {
        calc kalkulator = new calc(a, b);
        assertEquals(expected, kalkulator.tambah());
    }
    @ParameterizedTest(name = "Eksekusi ke- {index}, nilai: {arguments}")
    @ValueSource(ints= {2,4,6,8})
    void testGenap(int a) {
        calc kalkulator = new calc();
        assertTrue(kalkulator.cekEven(a));
    }

    private static Stream<Arguments> provideParameters() {
        return Stream.of(
                Arguments.of(2, 4, 6),
                Arguments.of(1, 2, 3),
                Arguments.of(100, 500, 600)
        );
    }
    @ParameterizedTest(name = "Eksekusi ke- {index}, nilai: {arguments}")
    @MethodSource ("provideParameters")
    void tambahparam(int a, int b, int expect) {
        calc kalkulator = new calc(a, b);
        int actual = kalkulator.tambah();
        assertEquals (expect, actual);
    }
    
}
