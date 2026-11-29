package ca.bcit.comp2522.strategydemo;

import java.util.ArrayList;
import java.util.List;

class ShoppingCart
{
    private ShippingStrategy shippingStrategy;
    private final List<Item> itemList;

    public ShoppingCart(final ShippingStrategy shippingStrategy,
                        final List<Item> itemList)
    {
        this.shippingStrategy = shippingStrategy;
        this.itemList = itemList;
    }

    public void addItem(final Item item)
    {
        itemList.add(item);
    }

    public void setShippingStrategy(final ShippingStrategy shippingStrategy)
    {
        this.shippingStrategy = shippingStrategy;
    }

    public double calculateShipping()
    {
        double weight = 0.0;

        for(final Item i : itemList)
        {
            weight += i.getWeightKg();
        }

        return shippingStrategy.calculateCost(weight);
    }
}
