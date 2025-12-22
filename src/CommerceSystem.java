import java.util.LinkedHashMap;
import java.util.Scanner;

public class CommerceSystem {
    private LinkedHashMap<String, Category> map;
    private Customer customer;

    public CommerceSystem(Customer customer) {
        map = new LinkedHashMap<>();
        this.customer = customer;
    }

    public void addCategory(Category category) {
        map.put(category.getName(), category);
    }

    public void start(Scanner sc) {
        while (true) {
            printOption();
            int option = -1;
            try {
                option = chooseOption(sc);
                if (option > map.size() || option < 0) {
                    throw new NotValidOptionException("유효한 값을 입력해주세요");
                }
            } catch (NumberFormatException e) {
                System.out.println("유효한 값을 입력해주세요");
            } catch (NotValidOptionException e) {
                System.out.println(e.getMessage());
            }
            if (option == 0) {
                System.out.println("커머스 플랫폼을 종료합니다.");
                break;
            } else if (option == 1) {
                printProduct(map.get("전자제품"));
                try {
                    option = chooseOption(sc);
                    if (option < 0 || option > map.get("전자제품").getProducts().size()) {
                        throw new NotValidOptionException("유효한 값을 입력해주세요");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("유효한 값을 입력해주세요");
                    continue;
                } catch (NotValidOptionException e) {
                    System.out.println(e.getMessage());
                    continue;
                }
                if (option != 0) {
                    Category category = map.get("전자제품");
                    Product product = category.getProducts().get(option - 1);
                    System.out.println("선택한 상품: " + product.getName() + " | " + product.getPrice() + " | "
                            + product.getExplain() + " | 재고: " + product.getStock());
                    printAddWishList(product.getName(), product.getPrice(), product.getExplain());
                    option = chooseOption(sc);
                    if (option == 1) {
                        System.out.println("장바구니에 추가할 상품의 개수를 입력하세요: " + "현재재고: " + product.getStock());
                        int num = 0;
                        try {
                            num = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("유효한 값을 입력하세요");
                        }
                        try {
                            customer.addProductToWishList(product, num);
                            System.out.println(product.getName() + "가 장바구니에 추가되었습니다.");
                        } catch (NotEnoughStockException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                }
            } else if (option == 2) {
                printProduct(map.get("의류"));
                try {
                    option = chooseOption(sc);
                    if (option < 0 || option > map.get("전자제품").getProducts().size()) {
                        throw new NotValidOptionException("유효한 값을 입력해주세요");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("유효한 값을 입력해주세요");
                    continue;
                } catch (NotValidOptionException e) {
                    System.out.println(e.getMessage());
                    continue;
                }
                if (option != 0) {
                    Category category = map.get("의류");
                    Product product = category.getProducts().get(option - 1);
                    System.out.println("선택한 상품: " + product.getName() + " | " + product.getPrice() + " | "
                            + product.getExplain() + " | 재고: " + product.getStock());
                    printAddWishList(product.getName(), product.getPrice(), product.getExplain());
                    option = chooseOption(sc);
                    if (option == 1) {
                        System.out.println("장바구니에 추가할 상품의 개수를 입력하세요: " + "현재재고: " + product.getStock());
                        int num = 0;
                        try {
                            num = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("유효한 값을 입력하세요");
                        }
                        try {
                            customer.addProductToWishList(product, num);
                            System.out.println(product.getName()+"가 장바구니에 추가되었습니다.");
                        } catch (NotEnoughStockException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                }
            } else if (option == 3) {
                printProduct(map.get("식품"));
                try {
                    option = chooseOption(sc);
                    if (option < 0 || option > map.get("전자제품").getProducts().size()) {
                        throw new NotValidOptionException("유효한 값을 입력해주세요");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("유효한 값을 입력해주세요");
                    continue;
                } catch (NotValidOptionException e) {
                    System.out.println(e.getMessage());
                    continue;
                }
                if (option != 0) {
                    Category category = map.get("식품");
                    Product product = category.getProducts().get(option - 1);
                    System.out.println("선택한 상품: " + product.getName() + " | " + product.getPrice() + " | "
                            + product.getExplain() + " | 재고: " + product.getStock());
                    printAddWishList(product.getName(), product.getPrice(), product.getExplain());
                    option = chooseOption(sc);
                    if (option == 1) {
                        System.out.println("장바구니에 추가할 상품의 개수를 입력하세요: " + "현재재고: " + product.getStock());
                        int num = 0;
                        try {
                            num = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("유효한 값을 입력하세요");
                        }
                        try {
                            customer.addProductToWishList(product, num);
                            System.out.println(product.getName()+"가 장바구니에 추가되었습니다.");
                        } catch (NotEnoughStockException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                }
            }
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    private int chooseOption(Scanner sc) {
        String line = sc.nextLine();
        int option = Integer.parseInt(line);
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

    private void printAddWishList(String name, int price, String explain) {
        System.out.println();
        System.out.println(name + " | " + price + " | " + explain);
        System.out.println("위 상품을 장바구니에 추가하시겠습니까?");
        System.out.println("1. 확인      2. 취소");
    }
}
