import org.example.InsufficientFundsException;
import org.example.Wallet;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class TestWallet {

    private Wallet wallet;

    @Nested
    class Deposit {

        @BeforeEach
        void setUp() {
            wallet = new Wallet();
            assertEquals(0, wallet.TotalMoney()); 
        }

        @Test
        void deposit_increasesTotal() {
            wallet.deposit(10_000);
            assertEquals(10_000, wallet.TotalMoney());
        }

        @Test
        void deposit_negative_throws() {
            assertThrows(IllegalArgumentException.class, () -> wallet.deposit(-100));
        }
    }

    @Nested
    class Withdraw {

        @BeforeEach
        void setUp() {
            wallet = new Wallet();
            wallet.deposit(100_000);
            assertEquals(100_000, wallet.TotalMoney()); // precondition: cash = 100000
        }

        @Test
        void withdraw_decreasesTotal() {
            int remaining = wallet.withdraw(10_000);
            assertEquals(90_000, remaining);
            assertEquals(90_000, wallet.TotalMoney());
        }

        @Test
        void withdraw_overBalance_throws() {
            assertThrows(InsufficientFundsException.class, () -> wallet.withdraw(100_100));
        }
    }

    @Test
    void testSetupWallet(){
        Wallet wallet = new Wallet();
        wallet.addCard("Kartu ATM");
        wallet.addCard("Kartu SIM");
        wallet.addMoney(10000);
        wallet.addMoney(50);
        wallet.setName("Javian");
    }

    @Test
    void testAddMoney() {
        Wallet wallet = new Wallet();
        wallet.addMoney(51_000);

        assertEquals(51_000, wallet.TotalMoney());
        assertEquals(1, wallet.getMoney().get(50_000));
        assertEquals(1, wallet.getMoney().get(1_000));
    }

    @Test
    void testAddMoneyInvalidAmount() {
        Wallet wallet = new Wallet();
        wallet.addMoney(150);

        assertEquals(0, wallet.TotalMoney());
    }

    @Test
    void testTakeMoneyWithdrawExactTotal() {
        Wallet wallet = new Wallet();
        wallet.addMoney(51_000);

        assertEquals("Uang berhasil diambil. Sisa saldo Anda Rp.0", wallet.takeMoney(51_000));
        assertEquals(0, wallet.TotalMoney());
    }

    @Test
    void testTakeMoneyWithdrawUsingMultipleNotes() {
        Wallet wallet = new Wallet();
        wallet.addMoney(10_000);
        wallet.addMoney(10_000);

        assertEquals("Uang berhasil diambil. Sisa saldo Anda Rp.0", wallet.takeMoney(20_000));
        assertEquals(0, wallet.TotalMoney());
    }

    @Test
    void testTakeMoneyRejectsUnavailableAmount() {
        Wallet wallet = new Wallet();
        wallet.addMoney(51_000); // 50k x1, 1k x1

        assertEquals("Uang tak mencukupi", wallet.takeMoney(1_100));
        assertEquals(51_000, wallet.TotalMoney());
    }















//    @ParameterizedTest
//    @CsvSource({
//            "2,3,2,3",
//            "4,5,4,5",
//            "10,20,20,10",
//            "67,89,67,89",
//            "1,1,1,1"
//    })
//    void testMoney(int a, int b,int c, int expected) {
//        Wallet wallet = new Wallet();
//        wallet.addMoney(a);
//        wallet.addMoney(b);
//        wallet.takeMoney(c);
//        assertEquals(expected, wallet.TotalMoney(), "Hasil penjumlahan salah");
//    }
//
//    @ParameterizedTest
//    @CsvSource({
//            "2,3,2,Uang Berhasil Diambil",
//            "4,5,3,Uang tak ditemukan",
//            "10,20,2, Uang tak ditemukan",
//            "67,89,67, Uang Berhasil Diambil",
//            "1,1,1, Uang Berhasil Diambil"
//    })
//    void testTakeMoney(int a,int b, int c, String expected) {
//        Wallet wallet = new Wallet();
//        wallet.addMoney(a);
//        wallet.addMoney(b);
//        assertEquals(expected, wallet.takeMoney(c), "output salah");
//    }
//
//    @ParameterizedTest
//    @CsvSource({
//            "2,3,2,Uang Berhasil Diambil",
//            "4,5,3,Uang tak ditemukan",
//            "10,20,2, Uang tak ditemukan",
//            "67,89,67, Uang Berhasil Diambil",
//            "1,1,1, Uang Berhasil Diambil"
//    })
//    void testCard(String a,String b, String c, String expected) {
//        Wallet wallet = new Wallet();
//        wallet.addCard(a);
//        wallet.addCard(b);
//        assertEquals(expected, wallet.takeCard(c), "output salah");
//    }

}
