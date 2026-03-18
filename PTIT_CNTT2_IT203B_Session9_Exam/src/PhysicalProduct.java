public class PhysicalProduct extends Product{
    private int weight;
    public PhysicalProduct(String id, String name, double price, int weight) {
        super(id, name, price);
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void displayInfo(){
        System.out.printf("ID: %s - Name: %s, Price: %.1f, Weight: %d", getId(), getName(), getPrice(), getWeight());
    }
}
