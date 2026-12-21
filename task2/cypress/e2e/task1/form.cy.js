// Task 1 - Form Test 1
// Fills out the checkout form (name, name, zip code) and asserts the
// order-confirmation result.

describe("Checkout form", () => {
  it("Form Test 1: completing the checkout form shows the order confirmation", () => {
    cy.login("standard_user", "secret_sauce");

    // Add an item to the cart and go to checkout
    cy.get(".inventory_item .btn_inventory").first().click();
    cy.get(".shopping_cart_link").click();
    cy.get("[data-test='checkout']").click();
    cy.url().should("include", "/checkout-step-one.html");

    // Fill out and submit the form
    cy.get("#first-name").type("Ali");
    cy.get("#last-name").type("Khan");
    cy.get("#postal-code").type("54000");
    cy.get("[data-test='continue']").click();

    cy.url().should("include", "/checkout-step-two.html");
    cy.get("[data-test='finish']").click();

    // Result: confirmation / success message
    cy.url().should("include", "/checkout-complete.html");
    cy.get(".complete-header").should("have.text", "Thank you for your order!");
  });
});
