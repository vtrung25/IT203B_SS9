
import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    private static ProductDatabase instance;
    private List<Product> products = new ArrayList();

    private ProductDatabase() {
    }

    public static ProductDatabase getInstance() {
        if (instance == null) {
            instance = new ProductDatabase();
        }

        return instance;
    }

    public List<Product> getAll() {
        return new ArrayList(this.products);
    }

    public Product getById(String id) {
        for(Product p : this.products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }

        return null;
    }

    public void add(Product p) {
        this.products.add(p);
    }

    public boolean update(Product p) {
        for(int i = 0; i < this.products.size(); ++i) {
            if (((Product)this.products.get(i)).getId().equals(p.getId())) {
                this.products.set(i, p);
                return true;
            }
        }

        return false;
    }

    public boolean delete(String id) {
        return this.products.removeIf((p) -> p.getId().equals(id));
    }
}
