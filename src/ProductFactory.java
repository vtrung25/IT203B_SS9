
public class ProductFactory {
    public static Product createPhysical(String id, String name, double price, double weight) {
        return new PhysicalProduct(id, name, price, weight);
    }

    public static Product createDigital(String id, String name, double price, double size) {
        return new DigitalProduct(id, name, price, size);
    }
}
