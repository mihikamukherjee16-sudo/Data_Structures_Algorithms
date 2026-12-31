package cs2110;
import static cs2110.Trading.optimalProfit1;
import static cs2110.Trading.optimalProfit2;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class optimalProfit1Test {
    @DisplayName("WHEN prices has an optimal profit possible for the given purchase and sale values" +
    "in prices, THEN the optimalProfit1 returns Maximum Profit")
    @Test
    void testMaxProf1() {
        int [] prices = {399, 405, 421, 305, 385,409, 425, 500};
        assertEquals(195, optimalProfit1(prices));
    }

    @DisplayName("WHEN prices has an optimal profit possible for the given purchase and sale values" +
            "in prices, THEN the optimalProfit2 returns Maximum Profit")
    @Test
    void testMaxProf2() {
        int [] prices = {399, 405, 421, 305, 385,409, 425, 500};
        assertEquals(195, optimalProfit2(prices));
    }

}
