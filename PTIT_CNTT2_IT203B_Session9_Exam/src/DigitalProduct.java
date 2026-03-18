public class DigitalProduct extends Product{
    private int size;
    public DigitalProduct(String id, String name, double price, int size) {
        super(id, name, price);
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void displayInfo(){
        System.out.printf("ID: %s - Name: %s, Price: %.1f, Size: %d", getId(), getName(), getPrice(), getSize());
    }
}
