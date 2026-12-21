// Extra Practice (bonus, not mandatory) - dropdown selection, logout flow,
// and cy.screenshot() mid-test.

describe("Bonus / extra practice", () => {
  beforeEach(() => {
    cy.login("standard_user", "secret_sauce");
  });

  it("selects a sort option from the dropdown and the page updates", () => {
    cy.get("[data-test='product-sort-container']").select("Price (low to high)");

    cy.get(".inventory_item_price").then(($prices) => {
      const values = [...$prices].map((el) => parseFloat(el.innerText.replace("$", "")));
      const sorted = [...values].sort((a, b) => a - b);
      expect(values).to.deep.equal(sorted);
    });

    cy.screenshot("sorted-by-price-low-to-high");
  });

  it("logs out and is shown the login page again", () => {
    cy.get("#react-burger-menu-btn").click();
    cy.get("#logout_sidebar_link").should("be.visible").click();

    cy.url().should("eq", Cypress.config().baseUrl + "/");
    cy.get("#login-button").should("be.visible");
  });
});
