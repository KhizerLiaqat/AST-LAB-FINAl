describe('Task 2 - Aliases', () => {
  beforeEach(() => {
    cy.visit('/')
  })

  it('stores an element as an alias and reuses it', () => {
    cy.get('[data-test="username"]').as('myAlias')
    cy.get('@myAlias').type('standard_user')
    cy.get('@myAlias').should('have.value', 'standard_user')
    cy.get('@myAlias').clear()
    cy.get('@myAlias').should('have.value', '')
  })
})
