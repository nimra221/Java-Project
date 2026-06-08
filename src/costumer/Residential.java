package costumer;
public class Residential extends Consumer
{
    @Override
    public double calculateBill(int units)
    {
        return units * 5;
    }
}