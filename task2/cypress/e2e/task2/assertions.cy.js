// Task 2 - Assertion Practice + Negative Assertion

describe("Assertion practice", () => {
  beforeEach(() => {
    cy.login("standard_user", "secret_sauce");
  });

  it("asserts an element is visible (cy.should('be.visible'))", () => {
    cy.get(".shopping_cart_link").should("be.visible");
  });

  it("asserts an element's exact text (cy.should('have.text', ...))", () => {
    cy.get(".title").should("have.text", "Products");
  });

  it("asserts an element's attribute (cy.should('have.attr', ...))", () => {
    cy.get(".inventory_item button")
      .first()
      .should("have.attr", "data-test")
      .and("include", "add-to-cart");
  });

  it("Negative assertion: the error banner does not exist on a successful page", () => {
    cy.get("[data-test='error']").should("not.exist");
  });
});
