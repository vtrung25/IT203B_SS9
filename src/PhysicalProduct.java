
public class PhysicalProduct extends Product {
    private double weight;

    public PhysicalProduct() {
    }

    public PhysicalProduct(String id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    public double getWeight() {
        return this.weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void displayInfo() {
        System.out.println("Product Type: Physical");
        System.out.println("ID: " + this.getId());
        System.out.println("Name: " + this.getName());
        System.out.println("Price: " + this.getPrice());
        System.out.println("Weight(kg): " + this.weight);
    }
}
