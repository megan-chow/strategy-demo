package ca.bcit.comp2522.strategydemo;

public class ExpressShipping implements ShippingStrategy
{
    private static final double BASE_PRICE = 10;
    private static final double RATE = 2;

    @Override
    public double calculateCost(final double weightKg)
    {
        return BASE_PRICE + RATE * weightKg;
    }
}
