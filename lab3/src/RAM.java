public class RAM {
    private int value;
    private int Price;
    private double Benefit;
    RAM(int value, int Price) {
        this.value=value;
        this.Price=Price;
        this.Benefit= (double)value / Price;
    }
    public int getValue() {
        return value;
    }
    public int getPrice() {
        return Price;
    }
    public double getBenefit() {
        return Benefit;
    }
    public void setPrice(int Price) {
        this.Price = Price;
    }
    public void setValue(int value) {
        this.value = value;
    }

}
