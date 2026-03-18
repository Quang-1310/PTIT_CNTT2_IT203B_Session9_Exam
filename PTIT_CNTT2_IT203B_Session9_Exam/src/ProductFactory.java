import java.util.Scanner;

public class ProductFactory {
    public Product CreateProduct(int type, Scanner sc){
        switch (type){
            case 1:
                System.out.print("Mời bạn nhập ID: ");
                String id = sc.nextLine();
                System.out.print("Mời bạn nhập tên sản phẩm: ");
                String name = sc.nextLine();
                System.out.print("Mời bạn nhập giá sản phẩm: ");
                double price = Double.parseDouble(sc.nextLine());
                System.out.print("Mời bạn nhập cân nặng của sản phẩm: ");
                int weight = Integer.parseInt(sc.nextLine());
                return new PhysicalProduct(id, name, price, weight);


            case 2:
                System.out.print("Mời bạn nhập ID: ");
                String idDigitalProduct = sc.nextLine();
                System.out.print("MỜi bạn nhập tên sản phẩm: ");
                String nameDigitalProduct = sc.nextLine();
                System.out.print("Mời bạn nhập giá sản phẩm: ");
                double priceDigitalProduct = Double.parseDouble(sc.nextLine());
                System.out.print("Mời bạn nhập kích cỡ của sản phẩm: ");
                int sizeDigitalProduct = Integer.parseInt(sc.nextLine());
                return new PhysicalProduct(idDigitalProduct, nameDigitalProduct, priceDigitalProduct, sizeDigitalProduct);


            default:
                System.out.println("Lựa chọn không hợp lệ");
        }
        return null;
    }
}
