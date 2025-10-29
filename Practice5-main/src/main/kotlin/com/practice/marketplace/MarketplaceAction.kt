package com.practice.marketplace

/**
 * Abstract action for cart operations.
 */
abstract class MarketplaceAction {
    abstract fun execute(cart: Cart, product: Product? = null)
}

/**
 * ADD product
 */
class AddProductAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        if (product != null) cart.addProduct(product)
        println("Product added to cart!")
    }
}

/**
 * REMOVE product
 */
class RemoveProductAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        if (product != null) cart.removeProduct(product)
        println("Product removed from cart!")
    }
}

/**
 * VIEW cart
 */
class ViewCartAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        cart.printCart()
    }
}
