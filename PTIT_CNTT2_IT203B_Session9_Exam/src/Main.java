import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductFactory productFactory = new ProductFactory();
        ProductDatabase productDatabase = new ProductDatabase();
        productDatabase.
        int choice;
        do {
            System.out.printf("""
                    ---------------------- QUẢN LÝ LÝ SẢN PHẨM ----------------------
                    1. Thêm mới sản phẩm
                    2. Xem danh sách sản phẩm
                    3. Cập nhật thông tin sản phẩm
                    4. Xoá sản phẩm
                    5. Thoát
                    -----------------------------------------------------------------
                    """);
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    int subChoice;
                    System.out.print("""
                            1. Loại 1: Physical Product
                            2. Loại 2: Digital Product
                           
                            """);
                    System.out.print("Lựa chọn của bạn: ");
                    subChoice = Integer.parseInt(sc.nextLine());
                    Product newProduct = productFactory.CreateProduct(subChoice, sc);
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
            }
        }while(choice != 5);
    }
}