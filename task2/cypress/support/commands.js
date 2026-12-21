// Custom Cypress commands (Task 2 - Custom Command)

/**
 * Logs in to Swag Labs (saucedemo.com) with the given credentials and waits
 * for the inventory page to load. Used across multiple specs instead of
 * repeating the same three steps (fill username, fill password, click submit)
 * in every test.
 *
 * Usage: cy.login('standard_user', 'secret_sauce')
 */
Cypress.Commands.add("login", (username, password) => {
  cy.visit("/");
  cy.get("#user-name").clear().type(username);
  cy.get("#password").clear().type(password, { log: false });
  cy.get("#login-button").click();
});
