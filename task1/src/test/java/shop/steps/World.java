package shop.steps;

import shop.Cart;

/**
 * Shared state injected (via cucumber-picocontainer) into every step
 * definition class for a single scenario. One World instance is created
 * per scenario, so state never leaks between scenarios. (Task 2G)
 */
public class World {

    private Cart cart;
    private RuntimeException lastException;

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public RuntimeException getLastException() {
        return lastException;
    }

    public void setLastException(RuntimeException lastException) {
        this.lastException = lastException;
    }

    public void reset() {
        this.cart = new Cart();
        this.lastException = null;
    }
}
