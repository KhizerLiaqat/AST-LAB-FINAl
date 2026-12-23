package shop;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class CartHooks {
    private final World world;

    public CartHooks(World world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @AfterStep
    public void reportFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            String details = world.caughtException == null ? "" :
                    " | Caught exception: " + world.caughtException.getMessage();
            scenario.attach("Failed step in: " + scenario.getName() + details,
                    "text/plain", "Failure details");
        }
    }

    @After
    public void cleanUp() {
        world.cart = null;
        world.caughtException = null;
    }
}
