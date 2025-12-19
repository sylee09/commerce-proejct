import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product product1 = new Product("ps5", 500000, "콘솔 게임기입니다.", 40000);
        Product product2 = new Product("nintendo", 300000, "콘솔 게임기입니다.", 90000);
        Product product3 = new Product("MacBook Pro", 3000000, "맥북 프로 노트북입니다.", 1000);

        List<Product> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);
        products.add(product3);

        Scanner sc = new Scanner(System.in);
        chooseOption(products, sc);
    }

    private static void chooseOption(List<Product> products, Scanner sc) {
        printOption(products);
        int option = sc.nextInt();
        if (option == 0) {
            System.out.println("커머스 플랫폼을 종료합니다.");
        }
    }

    // 상품 목록 출력, 상품 목록 번호가 선택 옵션, 0은 프로그램 종료
    private static void printOption(List<Product> products) {
        System.out.println("[ 실시간 커머스 플랫폼 - 전자제품 ]");

        for (int idx = 1; idx <= products.size(); idx++) {
            Product p = products.get(idx - 1);
            System.out.printf("%d. %-18s | %8d원 | %-20s\n", idx, p.getName(), p.getPrice(), p.getExplain());
        }
        System.out.printf("0. %-16s | 프로그램 종료\n", "종료");
    }
}