import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommerceSystem {

    private List<Product> products;

    public CommerceSystem() {
        this(new ArrayList<Product>());
    }

    public CommerceSystem(List<Product> products) {
        this.products = products;
    }

    public void start(Scanner sc) {
        chooseOption(sc);
    }

    private void chooseOption(Scanner sc) {
        printOption();
        int option = sc.nextInt();
        if (option == 0) {
            System.out.println("커머스 플랫폼을 종료합니다.");
        }
    }

    // 상품 목록 출력, 상품 목록 번호가 선택 옵션, 0은 프로그램 종료
    private void printOption() {
        System.out.println("[ 실시간 커머스 플랫폼 - 전자제품 ]");
        // products에 아무런 product가 없을시 printProduct()에서 IndexOutOfBoundsException 발생
        // 위 경우 프로그램 종료 옵션만 출력하게 함
        try {
            printProduct();
        } catch (IndexOutOfBoundsException e) {

        }finally {
            System.out.printf("0. %-16s | 프로그램 종료\n", "종료");
        }
    }

    private void printProduct() {
        for (int idx = 1; idx <= products.size(); idx++) {
            Product p = products.get(idx - 1);
            System.out.printf("%d. %-18s | %8d원 | %-20s\n", idx, p.getName(), p.getPrice(), p.getExplain());
        }
    }

    public List<Product> getProducts() {
        return products;
    }
}
