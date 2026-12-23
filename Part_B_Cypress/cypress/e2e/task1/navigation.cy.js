describe('Task 1 - Navigation', () => {
  it('uses the All Items menu link to return to the products page', () => {
    cy.visit('/')
    cy.login()
    cy.get('.shopping_cart_link').click()
    cy.get('.title').should('have.text', 'Your Cart')

    cy.get('#react-burger-menu-btn').click()
    cy.get('#inventory_sidebar_link').should('be.visible').click()

    cy.location('pathname').should('eq', '/inventory.html')
    cy.get('.title').should('have.text', 'Products')
  })

  it('visits the products and shopping cart pages in sequence', () => {
    cy.visit('/')
    cy.login()
    cy.get('.title').should('have.text', 'Products')
    cy.location('pathname').should('eq', '/inventory.html')
    cy.get('.shopping_cart_link').click()
    cy.get('.title').should('have.text', 'Your Cart')
    cy.location('pathname').should('eq', '/cart.html')
  })
})
