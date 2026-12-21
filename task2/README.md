# Task 2 - Cypress E2E

CSE482 Automated Software Testing lab, Part B.

## Target

https://www.saucedemo.com (Swag Labs demo store).

## Setup

```bash
npm install
npx cypress verify
```

## Running

```bash
npx cypress run     # headless, what grading would run
npx cypress open    # interactive
```

18 tests, all passing across 8 spec files.

## Layout

```
cypress.config.js
cypress/support/commands.js         custom cy.login() command
cypress/e2e/task1/
  login.cy.js                       Login 1, 2, 3
  navigation.cy.js                  Navigation 1, 2
  form.cy.js                        Form 1 (checkout)
  bonus.cy.js                       extra: sort dropdown, logout, cy.screenshot()
cypress/e2e/task2/
  assertions.cy.js                  3 assertion types + 1 negative assertion
  aliases.cy.js                     alias set once, reused twice
  custom-command.cy.js              cy.login() in use
  hooks.cy.js                       beforeEach + cy.contains()
screenshots_submission/             terminal run screenshots
```

## Task 1 tests

- Login 1: valid login lands on /inventory.html
- Login 2: wrong password shows the error banner
- Login 3: empty fields shows "Username is required"
- Navigation 1: clicking a product opens its detail page, heading matches
- Navigation 2: Products page then Cart page, correct heading and URL on both
- Form 1: fills and submits the checkout form, checks the confirmation message

## Task 2 extras

- 3 assertion types (be.visible, have.text, have.attr) on different elements, plus a not.exist check
- an alias set with .as() and reused twice in the same test
- a custom command, cy.login(), used in 4+ spec files
- a beforeEach() hook running cy.visit() once per test, plus a cy.contains() example

## Note

standard_user / secret_sauce are the public demo credentials shown right on the saucedemo login page, this is a public practice site, not a real account.
