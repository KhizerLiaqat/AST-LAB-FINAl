// SauceDemo publishes these demonstration account credentials.
Cypress.Commands.add('login', (username = 'standard_user', password = 'secret_sauce') => {
  cy.get('[data-test="username"]').clear().type(username)
  cy.get('[data-test="password"]').clear().type(password, { log: false })
  cy.get('[data-test="login-button"]').click()
})
