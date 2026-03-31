package org.example.shoppingcart;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CartCalculatorTest {

    @Test
    public void testCalculateTotal() {
        double[] prices = {10.0, 5.0, 2.5};
        int[] quantities = {2, 3, 4};

        double result = CartCalculator.calculateTotal(prices, quantities);

        assertEquals(10*2 + 5*3 + 2.5*4, result);
    }
}
