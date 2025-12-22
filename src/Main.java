import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Customer customer = new Customer("lee", "123@gmail.com", "A");
        CommerceSystem commerceSystem = new CommerceSystem(customer);
        ArrayList<Product> products1 = new ArrayList<>();
        products1.add(new Product("ps5", 500000, "콘솔 게임기입니다.", 40000));
        products1.add(new Product("nintendo", 300000, "콘솔 게임기입니다.", 90000));
        products1.add(new Product("MacBook Pro", 3000000, "맥북 프로 노트북입니다.", 1000));
        Category electronic = new Category("전자제품", products1);
        commerceSystem.addCategory(electronic);

        ArrayList<Product> products2 = new ArrayList<>();
        products2.add(new Product("뉴발란스 트레이닝 복", 150000, "뉴발란스 트레이닝 복입니다.", 30000));
        products2.add(new Product("아디다스 저지", 120000, "아디다스 저지입니다.", 10000));
        products2.add(new Product("나이키 운동화", 89000, "나이키 운동화입니다", 500));
        Category cloth = new Category("의류", products2);
        commerceSystem.addCategory(cloth);

        ArrayList<Product> products3 = new ArrayList<>();
        products3.add(new Product("삼겹살", 30000, "삼겹살입니다", 300));
        products3.add(new Product("감자탕", 48000, "감자탕입니다", 200));
        products3.add(new Product("만두", 89000, "만두입니다", 700));
        Category meal = new Category("식품", products3);
        commerceSystem.addCategory(meal);

        commerceSystem.start(sc);
    }
}