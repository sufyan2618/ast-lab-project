// Task 1 - Navigation Tests 1 and 2

describe("Navigation", () => {
  beforeEach(() => {
    cy.login("standard_user", "secret_sauce");
    cy.url().should("include", "/inventory.html");
  });

  it("Navigation Test 1: clicking a product name opens its detail page with a matching heading", () => {
    let productName;
    cy.get(".inventory_item_name")
      .first()
      .then(($el) => {
        productName = $el.text();
      });

    cy.get(".inventory_item_name").first().click();

    cy.url().should("include", "/inventory-item.html");
    cy.get(".inventory_details_name").then(($el) => {
      expect($el.text()).to.eq(productName);
    });
  });

  it("Navigation Test 2: visiting the Products page then the Cart page shows the correct heading on each", () => {
    // Page 1: Products (already here from beforeEach)
    cy.get(".title").should("have.text", "Products");
    cy.url().should("include", "/inventory.html");

    // Page 2: Cart
    cy.get(".shopping_cart_link").click();
    cy.get(".title").should("have.text", "Your Cart");
    cy.url().should("include", "/cart.html");
  });
});
