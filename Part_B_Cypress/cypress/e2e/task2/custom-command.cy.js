describe('Task 2 - Custom command', () => {
  beforeEach(() => {
    cy.visit('/')
  })

  it('logs in using the reusable login command', () => {
    cy.login()
    cy.location('pathname').should('eq', '/inventory.html')
    cy.get('.title').should('have.text', 'Products')
  })
})
