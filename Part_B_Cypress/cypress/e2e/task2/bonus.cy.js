describe('Task 2 - Extra practice', () => {
  beforeEach(() => {
    cy.visit('/')
    cy.login()
  })

  it('sorts products by price from low to high', () => {
    cy.get('[data-test="product-sort-container"]').select('lohi')
    cy.get('[data-test="product-sort-container"]').should('have.value', 'lohi')
    cy.get('.inventory_item_price').should(($prices) => {
      const prices = [...$prices].map((element) =>
        Number(element.textContent.replace('$', ''))
      )
      expect(prices.length).to.be.greaterThan(1)
      expect(prices).to.deep.equal([...prices].sort((a, b) => a - b))
    })
  })

  it('logs out and returns to the login page', () => {
    cy.get('#react-burger-menu-btn').click()
    cy.contains('a', 'Logout').should('be.visible').click()
    cy.location('pathname').should('eq', '/')
    cy.get('[data-test="login-button"]').should('be.visible')
  })
})
