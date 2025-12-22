import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Customer {
    private String name;
    private String email;
    private String grade;
    private HashMap<Product, Integer> wishList = new HashMap<>();

    public Customer(String name, String email, String grade) {
        this.name = name;
        this.email = email;
        this.grade = grade;
    }

    public void addProductToWishList(Product product, int num) {
        if (product.haveEnoughStock(num)) {
            wishList.put(product, num);

        } else {
            throw new NotEnoughStockException("상품 재고가 부족합니다.");
        }
    }

    public void deleteProductToWishList(Product product) {
        wishList.remove(product);
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getGrade() {
        return grade;
    }

    public HashMap<Product, Integer> getWishList() {
        return wishList;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void purchaseWishList() {
        for (Map.Entry<Product, Integer> entry : wishList.entrySet()) {
            Product p = entry.getKey();
            int num = entry.getValue();
            p.setStock(p.getStock() - num);
        }
        wishList.clear();
    }
}
