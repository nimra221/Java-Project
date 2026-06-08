package costumer;

public class Industrial extends Consumer
{
    @Override
    public double calculateBill(int units)
    {
        return units * 10;
    }
}