// Task 1 - Login Tests 1, 2 and 3
// Target site: https://www.saucedemo.com (Swag Labs)

describe("Login", () => {
  beforeEach(() => {
    cy.visit("/");
  });

  it("Login Test 1: valid username and password lands on the products (dashboard) page", () => {
    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("secret_sauce", { log: false });
    cy.get("#login-button").click();

    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("be.visible").and("have.text", "Products");
  });

  it("Login Test 2: an incorrect password shows an error message", () => {
    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("wrong_password", { log: false });
    cy.get("#login-button").click();

    cy.get("[data-test='error']")
      .should("be.visible")
      .and("contain.text", "Username and password do not match any user in this service");
    // still on the login page
    cy.url().should("eq", Cypress.config().baseUrl + "/");
  });

  it("Login Test 3: leaving both fields empty shows a validation message", () => {
    cy.get("#login-button").click();

    cy.get("[data-test='error']")
      .should("be.visible")
      .and("contain.text", "Username is required");
  });
});
