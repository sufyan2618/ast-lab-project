package shop.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import shop.Cart;

import java.nio.charset.StandardCharsets;

/**
 * Lifecycle hooks (Task 2D). Injected with the same World instance used by
 * the step definition classes, via cucumber-picocontainer.
 */
public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    /** Creates a brand new, empty cart before every scenario. */
    @Before
    public void createFreshCart(Scenario scenario) {
        world.reset();
    }

    /** Clears scenario state once the scenario has finished. */
    @After
    public void cleanUp(Scenario scenario) {
        world.setCart(null);
        world.setLastException(null);
    }

    /**
     * After each step, if the scenario has already failed, attach a short
     * diagnostic note (cart contents / total) to the Cucumber report so
     * failures are easier to diagnose from the HTML report alone.
     */
    @AfterStep
    public void attachFailureDiagnostics(Scenario scenario) {
        if (scenario.isFailed()) {
            Cart cart = world.getCart();
            String snapshot = cart == null
                    ? "No cart has been created yet."
                    : String.format(
                            "subtotal=$%.2f, discountedSubtotal=$%.2f, shipping=$%.2f, total=$%.2f, lastException=%s",
                            cart.getSubtotal(),
                            cart.getDiscountedSubtotal(),
                            cart.getShippingCost(),
                            cart.getTotal(),
                            world.getLastException() == null ? "none" : world.getLastException().getMessage());
            scenario.log("Step failed. Cart snapshot -> " + snapshot);
            scenario.attach(
                    ("Scenario: " + scenario.getName() + System.lineSeparator() + "Cart snapshot: " + snapshot)
                            .getBytes(StandardCharsets.UTF_8),
                    "text/plain",
                    "failure-diagnostics");
        }
    }
}
