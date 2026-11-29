package ca.bcit.comp2522.strategydemo;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart
{
    private ShippingStrategy shippingStrategy;
    private final List<Item> itemList;

    ShoppingCart()
    {
        itemList = new ArrayList<>();
    }

    void setShippingStrategy(final ShippingStrategy shippingStrategy)
    {
        this.shippingStrategy = shippingStrategy;
    }

    void addItem(final Item item)
    {
        itemList.add(item);
    }

    double calculateShipping()
    {
        double weight = 0.0;

        for(final Item i : itemList)
        {
            weight += i.getWeightKg();
        }

        return shippingStrategy.calculateCost(weight);
    }
}
