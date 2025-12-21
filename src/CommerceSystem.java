import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class CommerceSystem {
    private LinkedHashMap<String, Category> map;

    public CommerceSystem() {
        map = new LinkedHashMap<>();
    }

    public void addCategory(Category category) {
        map.put(category.getName(), category);
    }

    public void start(Scanner sc) {
        while (true) {
            printOption();
            int option = chooseOption(sc);
            if (option == 0) {
                System.out.println("커머스 플랫폼을 종료합니다.");
                break;
            } else if (option == 1) {
                printProduct(map.get("전자제품"));
                option = chooseOption(sc);
                if (option != 0) {
                    Category category = map.get("전자제품");
                    Product product = category.getProducts().get(option - 1);
                    System.out.println("선택한 상품: " + product.getName() + " | " + product.getPrice() + " | "
                            + product.getExplain() + " | 재고: " + product.getStock());
                }
            } else if (option == 2) {
                printProduct(map.get("의류"));
                option = chooseOption(sc);
                if (option != 0) {
                    Category category = map.get("의류");
                    Product product = category.getProducts().get(option - 1);
                    System.out.println("선택한 상품: " + product.getName() + " | " + product.getPrice() + " | "
                            + product.getExplain() + " | 재고: " + product.getStock());
                }
            } else if (option == 3) {
                printProduct(map.get("식품"));
                option = chooseOption(sc);
                if (option != 0) {
                    Category category = map.get("식품");
                    Product product = category.getProducts().get(option - 1);
                    System.out.println("선택한 상품: " + product.getName() + " | " + product.getPrice() + " | "
                            + product.getExplain() + " | 재고: " + product.getStock());
                }
            }
        }
    }

    private int chooseOption(Scanner sc) {
        int option = sc.nextInt();
        return option;
    }

    // 상품 목록 출력, 상품 목록 번호가 선택 옵션, 0은 프로그램 종료
    private void printOption() {
        System.out.println("[ 실시간 커머스 플랫폼 메인 ]");
        printCategory();
        System.out.println("0. 종료     | 프로그램 종료");
    }

    private void printCategory() {
        int idx = 1;
        for (String key : map.keySet()) {
            System.out.println(idx + ". " + key);
            idx++;
        }
    }

    private void printProduct(Category category) {
        System.out.println("[ " + category.getName() + " 카테고리 ]");
        int size = category.getProducts().size();
        for (int idx = 1; idx <= size; idx++) {
            Product p = category.getProducts().get(idx - 1);
            System.out.printf("%d. %-18s | %8d원 | %-20s\n", idx, p.getName(), p.getPrice(), p.getExplain());
        }
        System.out.println("0. 뒤로가기");
    }
}
