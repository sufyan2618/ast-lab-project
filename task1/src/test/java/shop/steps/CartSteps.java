package shop.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import shop.Cart;

import java.util.List;
import java.util.Map;

/**
 * Step definitions for the shopping cart feature files. No business logic
 * lives here (Task 1D) - every step simply drives or asserts against the
 * {@link Cart} class. State is shared across steps via the injected
 * {@link World} (Task 2G).
 */
public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    // ---------------------------------------------------------------
    // Given
    // ---------------------------------------------------------------

    @Given("the cart is empty")
    public void theCartIsEmpty() {
        world.setCart(new Cart());
    }

    // ---------------------------------------------------------------
    // When
    // ---------------------------------------------------------------

    @When("the customer adds {int} x {string} to the cart")
    public void theCustomerAddsXToTheCart(int quantity, String item) {
        world.getCart().addItem(item, quantity);
    }

    @When("the customer removes {string} from the cart")
    public void theCustomerRemovesFromTheCart(String item) {
        world.getCart().removeItem(item);
    }

    @When("the customer applies the code {code}")
    public void theCustomerAppliesTheCode(String code) {
        world.getCart().applyDiscountCode(code);
    }

    @When("the customer adds these items:")
    public void theCustomerAddsTheseItems(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            String item = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity").trim());
            // A requested quantity of 0 means "do not add this item" - this lets the
            // same data-table step be reused from Scenario Outline Examples rows
            // where not every basket needs every item (Task 2A + 2B combined).
            if (quantity > 0) {
                world.getCart().addItem(item, quantity);
            }
        }
    }

    // --- Negative-path "attempts to" steps: these catch the exception
    //     instead of letting it propagate, so a later Then step can assert
    //     on its exact message (Task 1E / 2G). ---

    @When("the customer attempts to add {int} x {string} to the cart")
    public void theCustomerAttemptsToAddXToTheCart(int quantity, String item) {
        try {
            world.getCart().addItem(item, quantity);
            world.setLastException(null);
        } catch (RuntimeException ex) {
            world.setLastException(ex);
        }
    }

    @When("the customer attempts to apply the code {string}")
    public void theCustomerAttemptsToApplyTheCode(String code) {
        try {
            world.getCart().applyDiscountCode(code);
            world.setLastException(null);
        } catch (RuntimeException ex) {
            world.setLastException(ex);
        }
    }

    // ---------------------------------------------------------------
    // Then / And
    // ---------------------------------------------------------------

    @Then("the cart should contain {int} x {string}")
    public void theCartShouldContainX(int quantity, String item) {
        Assertions.assertTrue(world.getCart().containsItem(item),
                "Expected the cart to contain \"" + item + "\" but it did not");
        Assertions.assertEquals(quantity, world.getCart().quantityOf(item));
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String item) {
        Assertions.assertFalse(world.getCart().containsItem(item),
                "Expected the cart to NOT contain \"" + item + "\" but it did");
    }

    @Then("the subtotal should be {money}")
    public void theSubtotalShouldBe(Double expected) {
        Assertions.assertEquals(expected, world.getCart().getSubtotal(), 0.001);
    }

    @Then("the discounted subtotal should be {money}")
    public void theDiscountedSubtotalShouldBe(Double expected) {
        Assertions.assertEquals(expected, world.getCart().getDiscountedSubtotal(), 0.001);
    }

    @Then("the shipping cost should be {money}")
    public void theShippingCostShouldBe(Double expected) {
        Assertions.assertEquals(expected, world.getCart().getShippingCost(), 0.001);
    }

    @Then("the total should be {money}")
    public void theTotalShouldBe(Double expected) {
        Assertions.assertEquals(expected, world.getCart().getTotal(), 0.001);
    }

    @Then("an error {string} should be raised")
    public void anErrorShouldBeRaised(String expectedMessage) {
        Assertions.assertNotNull(world.getLastException(),
                "Expected an error to have been raised, but none was");
        Assertions.assertEquals(expectedMessage, world.getLastException().getMessage());
    }

    @And("no error should be raised")
    public void noErrorShouldBeRaised() {
        Assertions.assertNull(world.getLastException(),
                "Expected no error, but got: " + world.getLastException());
    }

    @Then("the applied discount code should be {code}")
    public void theAppliedDiscountCodeShouldBe(String code) {
        Assertions.assertEquals(code, world.getCart().getAppliedDiscountCode());
    }
}
