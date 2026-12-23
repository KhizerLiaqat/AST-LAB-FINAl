package shop;

import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Then;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class CartAssertions {
    private final World world;

    public CartAssertions(World world) {
        this.world = world;
    }

    @ParameterType("\\$[0-9]+(?:\\.[0-9]{1,2})?")
    public BigDecimal money(String value) {
        return new BigDecimal(value.substring(1));
    }

    @Then("the cart contains {int} {string}")
    public void contains(int quantity, String item) {
        assertEquals(quantity, world.cart.quantityOf(item));
    }

    @Then("the cart does not contain {string}")
    public void doesNotContain(String item) {
        assertFalse(world.cart.contains(item));
    }

    @Then("the subtotal is {double} dollars")
    public void subtotal(double expected) {
        assertMoney(BigDecimal.valueOf(expected), world.cart.subtotal());
    }

    @Then("the discounted subtotal is {money}")
    public void discountedSubtotal(BigDecimal expected) {
        assertMoney(expected, world.cart.discountedSubtotal());
    }

    @Then("the shipping is {money}")
    public void shipping(BigDecimal expected) {
        assertMoney(expected, world.cart.shipping());
    }

    @Then("the total is {money}")
    public void total(BigDecimal expected) {
        assertMoney(expected, world.cart.total());
    }

    @Then("the error is {string}")
    public void checkError(String expected) {
        assertNotNull(world.caughtException, "Expected an exception");
        assertEquals(expected, world.caughtException.getMessage());
    }

    @Then("no error occurs")
    public void noError() {
        assertNull(world.caughtException);
    }

    @Then("the discount outcome is {string}")
    public void discountOutcome(String outcome) {
        if ("No error".equals(outcome)) {
            noError();
        } else {
            checkError(outcome);
        }
    }

    private void assertMoney(BigDecimal expected, BigDecimal actual) {
        assertEquals(0, expected.compareTo(actual),
                () -> "Expected $" + expected + " but was $" + actual);
    }
}
