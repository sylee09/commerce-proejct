import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("ps5", 500000, "콘솔 게임기입니다.", 40000));
        products.add(new Product("nintendo", 300000, "콘솔 게임기입니다.", 90000));
        products.add(new Product("MacBook Pro", 3000000, "맥북 프로 노트북입니다.", 1000));
        CommerceSystem commerceSystem = new CommerceSystem(products);
        commerceSystem.start(sc);
    }
}