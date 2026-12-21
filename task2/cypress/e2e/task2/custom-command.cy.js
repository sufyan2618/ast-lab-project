// Task 2 - Custom Command usage
// Uses the cy.login() custom command (defined in cypress/support/commands.js)
// instead of repeating "fill username, fill password, click submit" by hand.

describe("Custom command: cy.login()", () => {
  it("logs in using the custom command and reaches the inventory page", () => {
    cy.login("standard_user", "secret_sauce");

    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");
  });

  it("can also be used to demonstrate a login failure path", () => {
    cy.login("standard_user", "not_the_right_password");

    cy.get("[data-test='error']").should("be.visible");
  });
});
