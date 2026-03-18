import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    private static List<Product> productList;

    ProductDatabase(){

    }

    public static List<Product> getList(){
        if(productList == null){
            productList = new ArrayList<>();
        }
        return productList;
    }

    public void addProduct(Product product){
        if(product != null){
            productList.add(product);
        }
    }

    public void editPrduct(Product product){
        for(int i = 0; i < productList.size(); i++){
            if(productList.get(i).getId().equals(product.getId())){
                productList.set(i, product);
            }
        }
    }

    public void deleteProduct(String id){
        for(int i = 0; i < productList.size(); i++){
            if(productList.get(i).getId().equals(id)){
                productList.remove(i);
            }
        }
    }

}
