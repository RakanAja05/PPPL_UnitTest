import java.util.stream.Stream;

import org.example.Owner;
import org.example.Wallet;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class WalletParameterizedTest {

    @ParameterizedTest(name = "deposit positif: {0}")
    @ValueSource(ints = {100, 1000, 10_000})
    void deposit_acceptsPositiveAmount(int amount) {
        Wallet wallet = new Wallet();
        wallet.deposit(amount);
        assertEquals(amount, wallet.TotalMoney());
    }

    @ParameterizedTest(name = "deposit negatif: {0}")
    @ValueSource(ints = {-1, -100, -10_000})
    void deposit_rejectsNegativeAmount(int amount) {
        Wallet wallet = new Wallet();
        assertThrows(IllegalArgumentException.class, () -> wallet.deposit(amount));
    }

    @ParameterizedTest(name = "valid deposit={0}, withdraw={1} => total={2}")
    @CsvFileSource(resources = "/wallet-valid.csv", numLinesToSkip = 1)
    void withdraw_validCases_fromCsvFile(int deposit, int withdraw, int expectedTotal) {
        Wallet wallet = new Wallet();
        wallet.deposit(deposit);
        if (withdraw > 0) {
            int actualTotal = wallet.withdraw(withdraw);
            assertEquals(expectedTotal, actualTotal);
        } else {
            assertEquals(expectedTotal, wallet.TotalMoney());
        }
    }

    @ParameterizedTest(name = "invalid init={0}, withdraw={1} throws {2}")
    @CsvFileSource(resources = "/wallet-invalid.csv", numLinesToSkip = 1)
    void withdraw_invalidCases_fromCsvFile(int initialDeposit, int withdraw, String exceptionType) throws Exception {
        Wallet wallet = new Wallet();
        wallet.deposit(initialDeposit);

        Class<?> expected = Class.forName(exceptionType);
        assertThrows((Class<? extends Throwable>) expected, () -> wallet.withdraw(withdraw));
    }

    private static Stream<Arguments> ownerProvider() {
        return Stream.of(
                Arguments.of(new Owner("01", "Alice", "alice@example.com")),
                Arguments.of(new Owner("02", "Bob", "bob@example.com"))
        );
    }

    @ParameterizedTest
    @MethodSource("ownerProvider")
    void setOwner_setsOwnerObject(Owner owner) {
        Wallet wallet = new Wallet();
        wallet.setOwner(owner);
        assertSame(owner, wallet.getOwner());
    }
}
