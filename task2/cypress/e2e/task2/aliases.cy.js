// Task 2 - Alias Practice

describe("Alias practice", () => {
  beforeEach(() => {
    cy.login("standard_user", "secret_sauce");
  });

  it("saves an element as an alias and reuses it later in the same test", () => {
    // Save the "Add to cart" button for the first product as an alias
    cy.get(".inventory_item").first().find("button").as("firstAddToCartButton");

    // Use the alias once to add the item to the cart
    cy.get("@firstAddToCartButton").click();
    cy.get(".shopping_cart_badge").should("have.text", "1");

    // Use the SAME alias again later in the test - it is now "Remove"
    cy.get("@firstAddToCartButton").should("have.text", "Remove");
    cy.get("@firstAddToCartButton").click();
    cy.get(".shopping_cart_badge").should("not.exist");
  });
});
