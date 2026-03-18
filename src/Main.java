
import java.util.List;
import java.util.Scanner;

public class Main {
    private static ProductDatabase database = ProductDatabase.getInstance();
    private static int idCounter = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while(true) {
            showMenu();
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine();
            if (!choice.isEmpty()) {
                switch (choice) {
                    case "1":
                        addProduct(scanner);
                        break;
                    case "2":
                        listProducts();
                        break;
                    case "3":
                        updateProduct(scanner);
                        break;
                    case "4":
                        deleteProduct(scanner);
                        break;
                    case "5":
                        System.out.println("Thoát chương trình.");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n\ud83d\udcdd ---------------------- QUẢN LÝ SẢN PHẨM ----------------------");
        System.out.println("1. Thêm mới sản phẩm");
        System.out.println("2. Xem danh sách sản phẩm");
        System.out.println("3. Cập nhật thông tin sản phẩm");
        System.out.println("4. Xoá sản phẩm");
        System.out.println("5. Thoát");
        System.out.println("-----------------------------------------------------------------------");
    }

    private static String nextId() {
        return String.valueOf(idCounter++);
    }

    private static void addProduct(Scanner scanner) {
        System.out.println("Chọn loại sản phẩm: 1. Physical  2. Digital");
        String t = scanner.nextLine();
        String id = nextId();
        System.out.print("Tên: ");
        String name = scanner.nextLine();
        System.out.print("Giá: ");
        double price = readDouble(scanner);
        if (t.equals("1")) {
            System.out.print("Trọng lượng(kg): ");
            double weight = readDouble(scanner);
            Product p = ProductFactory.createPhysical(id, name, price, weight);
            database.add(p);
            System.out.println("Đã thêm sản phẩm Physical với ID " + id);
        } else {
            System.out.print("Dung lượng(MB): ");
            double size = readDouble(scanner);
            Product p = ProductFactory.createDigital(id, name, price, size);
            database.add(p);
            System.out.println("Đã thêm sản phẩm Digital với ID " + id);
        }

    }

    private static double readDouble(Scanner scanner) {
        while(true) {
            String s = scanner.nextLine();

            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException var) {
                System.out.print("Giá trị không hợp lệ, nhập lại: ");
            }
        }
    }

    private static void listProducts() {
        List<Product> list = database.getAll();
        if (list.isEmpty()) {
            System.out.println("Không có sản phẩm nào.");
        } else {
            for(Product p : list) {
                p.displayInfo();
                System.out.println("----------------------");
            }

        }
    }

    private static void updateProduct(Scanner scanner) {
        System.out.print("Nhập ID sản phẩm cần cập nhật: ");
        String id = scanner.nextLine();
        Product existing = database.getById(id);
        if (existing == null) {
            System.out.println("Không tìm thấy sản phẩm với ID " + id);
        } else {
            System.out.print("Tên mới (để trống = giữ nguyên): ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) {
                existing.setName(name);
            }

            System.out.print("Giá mới (để trống = giữ nguyên): ");
            String priceStr = scanner.nextLine();
            if (!priceStr.isEmpty()) {
                try {
                    existing.setPrice(Double.parseDouble(priceStr));
                } catch (NumberFormatException var1) {
                    System.out.println("Giá không hợp lệ, huỷ cập nhật giá.");
                }
            }

            if (existing instanceof PhysicalProduct) {
                System.out.print("Trọng lượng mới (để trống = giữ nguyên): ");
                String w = scanner.nextLine();
                if (!w.isEmpty()) {
                    try {
                        ((PhysicalProduct)existing).setWeight(Double.parseDouble(w));
                    } catch (NumberFormatException var2) {
                        System.out.println("Trọng lượng không hợp lệ.");
                    }
                }
            } else if (existing instanceof DigitalProduct) {
                System.out.print("Dung lượng mới(MB) (để trống giữ nguyên): ");
                String s = scanner.nextLine();
                if (!s.isEmpty()) {
                    try {
                        ((DigitalProduct)existing).setSize(Double.parseDouble(s));
                    } catch (NumberFormatException var3) {
                        System.out.println("Dung lượng không hợp lệ.");
                    }
                }
            }

            boolean confirm = database.update(existing);
            System.out.println(confirm ? "Cập nhật thành công." : "Cập nhật thất bại.");
        }
    }

    private static void deleteProduct(Scanner scanner) {
        System.out.print("Nhập ID sản phẩm cần xóa: ");
        String id = scanner.nextLine();
        boolean confirm = database.delete(id);
        System.out.println(confirm ? "Xóa thành công." : "Không tìm thấy sản phẩm.");
    }
}
