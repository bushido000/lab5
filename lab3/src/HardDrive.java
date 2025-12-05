public class HardDrive {
    private int Mbvalue;
    private int Price;
    private double Benefit;
    public HardDrive(int value, int Price) {
        this.Mbvalue = value;
        this.Price = Price;
        this.Benefit = (double)value / Price;
        
    }
    public int getMbvalue() {
        return Mbvalue;
    }
    public int getPrice() {
        return Price;
    }
    public double getBenefit() {
        return Benefit;
    }

    public void setPrice(int price) {
        Price = price;
    }

    public void setMbvalue(int value) {
        this.Mbvalue = value;
    }
}
