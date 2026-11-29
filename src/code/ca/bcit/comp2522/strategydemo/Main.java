package ca.bcit.comp2522.strategydemo;

import java.util.ArrayList;

public class Main
{
    public static void main(final String[] args)
    {
        final ShoppingCart cart;

        cart = new ShoppingCart(new StandardShipping(), new ArrayList<>());

        cart.addItem(new Item("laptop", 2.1, 1199.99));
        cart.addItem(new Item("mouse", 0.15, 29.99));
        cart.addItem(new Item("keyboard", 1, 39.99));

        System.out.println("Standard shipping cost: " + cart.calculateShipping());

        cart.setShippingStrategy(new ExpressShipping());
        System.out.println("Express shipping cost: " + cart.calculateShipping());
    }
}
