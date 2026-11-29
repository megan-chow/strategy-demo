package ca.bcit.comp2522.strategydemo;

public class Main
{
    public static void main(final String[] args)
    {
        final ShoppingCart cart;

        cart = new ShoppingCart();

        cart.addItem(new Item("laptop", 2.1, 1199.99));
        cart.addItem(new Item("mouse", 0.15, 29.99));
        cart.addItem(new Item("keyboard", 1, 39.99));

        cart.setShippingStrategy(new StandardShipping());

        System.out.println("Standard shipping total cost: " + cart.calculateShipping());

        cart.setShippingStrategy(new ExpressShipping());
        System.out.println("Express shipping total cost: " + cart.calculateShipping());
    }
}
