package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;
import java.util.Map;

public class CartSteps {
    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @Given("an empty cart")
    public void anEmptyCart() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @When("the customer adds {int} {string}")
    public void addItem(int quantity, String item) {
        world.caughtException = null;
        try {
            world.cart.add(item, quantity);
        } catch (IllegalArgumentException exception) {
            world.caughtException = exception;
        }
    }

    @When("the customer removes {string}")
    public void removeItem(String item) {
        world.caughtException = null;
        world.cart.remove(item);
    }

    @When("the customer adds these items")
    public void addItems(DataTable table) {
        for (Map<String, String> row : table.asMaps(String.class, String.class)) {
            addItem(Integer.parseInt(row.get("quantity")), row.get("item"));
            if (world.caughtException != null) {
                throw new AssertionError("Unexpected error while adding items", world.caughtException);
            }
        }
    }

    @When("the customer applies discount {string}")
    public void applyDiscount(String code) {
        world.caughtException = null;
        try {
            world.cart.applyDiscount(code);
        } catch (IllegalArgumentException exception) {
            world.caughtException = exception;
        }
    }

    @When("the customer chooses discount option {string}")
    public void chooseDiscount(String code) {
        if ("NONE".equals(code)) {
            world.caughtException = null;
        } else {
            applyDiscount(code);
        }
    }
}
