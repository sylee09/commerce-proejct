import java.util.HashMap;
import java.util.Map;

public class Customer {
    private String name;
    private String email;
    private Grade grade;
    private HashMap<Product, Integer> wishList = new HashMap<>();

    public Customer(String name, String email, Grade grade) {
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

    public Grade getGrade() {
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

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public void purchaseWishList() {
        int totalPrice = getTotalPrice();
        totalPrice = totalPrice - (totalPrice * grade.getDiscount() / 100);
        System.out.println("주문이 완료되었습니다! 총 금액: " + totalPrice);
        for (Map.Entry<Product, Integer> entry : wishList.entrySet()) {
            Product p = entry.getKey();
            int num = entry.getValue();
            System.out.println(p.getName() + " 재고가 " + p.getStock() + "개 -> " + (p.getStock() - num) + "개로 업데이트되었습니다.");
            p.setStock(p.getStock() - num);
        }
        wishList.clear();
    }

    public void checkWishList() {
        System.out.println("[ 장바구니 내역 ]");
        int totalPrice = getTotalPrice();
        totalPrice = totalPrice - (totalPrice * grade.getDiscount() / 100);
        System.out.println();
        System.out.println("[ 총 주문 금액 ]");
        System.out.println(totalPrice + "원");
    }

    private int getTotalPrice() {
        int totalPrice = 0;
        for (Map.Entry<Product, Integer> entry : wishList.entrySet()) {
            Product p = entry.getKey();
            int num = entry.getValue();
            System.out.println(p.getName() + " | " + p.getPrice() + " | " + p.getExplain() + " | " + "수량: " + num);
            totalPrice += (p.getPrice() * num);
        }
        return totalPrice;
    }
}
