import UnitTest.UnitTest;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class mainTest {
    @Test
    void isPositive_shouldReturnTrue_ifNumberIsPositive() {
        assertTrue(UnitTest.isPositive(10));
    }

}
