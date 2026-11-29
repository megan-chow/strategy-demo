package ca.bcit.comp2522.strategydemo;

class Item
{
    private final String name;
    private final double weightKg;
    private final double price;

    Item(final String name,
         final double weightKg,
         final double price)
    {
        this.name = name;
        this.weightKg = weightKg;
        this.price = price;
    }

    public double getWeightKg()
    {
        return weightKg;
    }
}
