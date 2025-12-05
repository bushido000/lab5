public class DiskDrive {
    private boolean Diskovod;
    private int Price;

    DiskDrive(boolean Diskovod, int Price) {
        this.Diskovod = Diskovod;
        this.Price = Price;
    }
    public void setDiskovod(boolean Diskovod) {
        this.Diskovod = Diskovod;
    }
    public void setPrice(int Price) {
        this.Price = Price;
    }
    public int getPrice() {
        return Price;
    }
    public boolean getDiskovod() {
        return this.Diskovod;
    }
}
