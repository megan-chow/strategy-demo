package ca.bcit.comp2522.strategydemo;

public class StandardShipping implements ShippingStrategy
{
    private static final double BASE_PRICE = 3;
    private static final double RATE = 1;

    @Override
    public double calculateCost(final double weightKg)
    {
        return BASE_PRICE + RATE * weightKg;
    }
}
