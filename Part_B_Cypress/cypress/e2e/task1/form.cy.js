describe('Task 1 - Checkout form', () => {
  it('submits the customer information form and opens the overview', () => {
    cy.visit('/')
    cy.login()

    cy.contains('.inventory_item', 'Sauce Labs Backpack')
      .contains('button', 'Add to cart').click()
    cy.get('.shopping_cart_link').click()
    cy.get('.inventory_item_name').should('contain.text', 'Sauce Labs Backpack')

    cy.get('[data-test="checkout"]').click()
    cy.get('[data-test="firstName"]').type('Test')
    cy.get('[data-test="lastName"]').type('Customer')
    cy.get('[data-test="postalCode"]').type('12345')
    cy.get('[data-test="continue"]').click()

    cy.location('pathname').should('eq', '/checkout-step-two.html')
    cy.get('.title').should('have.text', 'Checkout: Overview')
    cy.get('.inventory_item_name').should('contain.text', 'Sauce Labs Backpack')
    // The test ends at the overview. It does not place an order.
  })
})
