import org.example.Wallet;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestWallet {

    Wallet wallet;

    @BeforeAll
    public static void InitClass() {
        System.out.println("=== Memulai Test Wallet ===");
    }

    @AfterAll
    public static void cleanClass() {
        System.out.println("=== Selesai Test Wallet ===");
    }

    @BeforeEach
    public void initMethod() {
        wallet = new Wallet();
    }

    @AfterEach
    public void cleanMethod() {
        int total = wallet.TotalMoney();
        System.out.println("Total uang di wallet = Rp." + total);
        System.out.println();
    }

    @Test
    void testAddMoney() {
        wallet.addMoney(51_000);

        assertEquals(51_000, wallet.TotalMoney());
        assertEquals(1, wallet.getMoney().get(50_000));
        assertEquals(1, wallet.getMoney().get(1_000));
    }

    @Test
    void testAddMoneyInvalidAmount() {
        wallet.addMoney(150);

        assertEquals(0, wallet.TotalMoney());
    }

    @Test
    void testTakeMoneyWithdrawExactTotal() {
        wallet.addMoney(51_000);

        assertEquals("Uang berhasil diambil. Sisa saldo Anda Rp.0", wallet.takeMoney(51_000));
        assertEquals(0, wallet.TotalMoney());
    }

    @Test
    void testTakeMoneyWithdrawUsingMultipleNotes() {
        wallet.addMoney(10_000);
        wallet.addMoney(10_000);

        assertEquals("Uang berhasil diambil. Sisa saldo Anda Rp.0", wallet.takeMoney(20_000));
        assertEquals(0, wallet.TotalMoney());
    }

    @Test
    void testTakeMoneyRejectsUnavailableAmount() {
        wallet.addMoney(51_000);

        assertEquals("Uang tak mencukupi", wallet.takeMoney(1_100));
        assertEquals(51_000, wallet.TotalMoney());
    }

    @Test
    void testAddCardStoresCardData() {
        wallet.addCard("1234");

        assertEquals(1, wallet.getCard().size());
        assertEquals("1234", wallet.getCard().get(0));
    }

    @Test
    void testTakeCardSuccess() {
        wallet.addCard("1234");

        assertEquals("Kartu Berhasil Diambil", wallet.takeCard(1234));
        assertEquals(0, wallet.getCard().size());
    }

    @Test
    void testTakeCardNotFound() {
        wallet.addCard("1234");

        assertEquals("Kartu tak ditemukan", wallet.takeCard(5678));
        assertEquals(1, wallet.getCard().size());
    }
}













