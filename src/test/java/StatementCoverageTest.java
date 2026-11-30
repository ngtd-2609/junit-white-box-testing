import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StatementCoverageTest {

    @Test
    void countsOnePositiveNumber() {
        assertEquals(1, PositiveCounter.countPositive(5, -3));
    }
}
