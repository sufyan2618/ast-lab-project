// Task 2 - beforeEach Hook
// cy.visit() runs once before EVERY test in this file via beforeEach(),
// instead of being repeated inside each individual test.

describe("beforeEach hook demonstration", () => {
  beforeEach(() => {
    cy.visit("/");
  });

  it("test 1: the login form is visible after the shared visit", () => {
    cy.get("#login-button").should("be.visible");
  });

  it("test 2: the accepted-usernames helper text is visible after the shared visit", () => {
    cy.contains("Accepted usernames are:").should("be.visible");
  });

  it("test 3: using cy.contains() to find an element by its text content", () => {
    // Task 2 - Extra Practice: cy.contains() instead of a CSS selector
    cy.contains("Login").should("be.visible").and("have.attr", "type", "submit");
  });
});
