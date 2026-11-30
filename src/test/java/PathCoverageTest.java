import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PathCoverageTest {

    @Test
    void countsTwoPositiveNumbers() {
        assertEquals(2, PositiveCounter.countPositive(5, 3));
    }

    @Test
    void countsOnlySecondPositiveNumber() {
        assertEquals(1, PositiveCounter.countPositive(-5, 3));
    }

    @Test
    void countsNoPositiveNumbers() {
        assertEquals(0, PositiveCounter.countPositive(-5, 0));
    }
}
