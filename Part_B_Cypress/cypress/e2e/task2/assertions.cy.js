describe('Task 2 - Assertion practice', () => {
  beforeEach(() => {
    cy.visit('/')
  })

  it('checks that the login button is visible', () => {
    cy.get('[data-test="login-button"]').should('be.visible')
  })

  it('checks the login logo text', () => {
    cy.get('.login_logo').should('have.text', 'Swag Labs')
  })

  it('checks the password field type attribute', () => {
    cy.get('[data-test="password"]').should('have.attr', 'type', 'password')
  })

  it('checks that no error exists before login is attempted', () => {
    cy.get('[data-test="error"]').should('not.exist')
  })
})
