describe('Task 1 - Login', () => {
  it('logs in with valid credentials and opens the products page', () => {
    cy.visit('/')
    cy.get('[data-test="username"]').type('standard_user')
    cy.get('[data-test="password"]').type('secret_sauce', { log: false })
    cy.get('[data-test="login-button"]').click()

    cy.location('pathname').should('eq', '/inventory.html')
    cy.get('.title').should('have.text', 'Products')
    cy.screenshot('task1-valid-login-dashboard')
  })

  it('displays an error for an incorrect password', () => {
    cy.visit('/')
    cy.get('[data-test="username"]').type('standard_user')
    cy.get('[data-test="password"]').type('wrong_password', { log: false })
    cy.get('[data-test="login-button"]').click()

    cy.get('[data-test="error"]').should('be.visible')
      .and('contain.text', 'Username and password do not match')
  })

  it('displays a validation error when both fields are empty', () => {
    cy.visit('/')
    cy.get('[data-test="username"]').should('have.value', '')
    cy.get('[data-test="password"]').should('have.value', '')
    cy.get('[data-test="login-button"]').click()

    cy.get('[data-test="error"]').should('be.visible')
      .and('contain.text', 'Username is required')
  })
})
