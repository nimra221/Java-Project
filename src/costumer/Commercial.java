package costumer;

public class Commercial extends Consumer
{
    @Override
    public double calculateBill(int units)
    {
        return units * 8;
    }
}