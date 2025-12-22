import java.util.*;

public class CommerceSystem {
    private LinkedHashMap<String, Category> map;
    private Customer customer;
    static int idx = 1;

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
                if (customer.getWishList().isEmpty() && option != 6) {
                    if (option > map.size()) {
                        throw new NotValidOptionException("유효한 값을 입력해주세요");
                    }
                } else if (!customer.getWishList().isEmpty()) {
                    if (option > 6 || option < 0) {
                        throw new NotValidOptionException("유효한 값을 입력해주세요");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("유효한 값을 입력해주세요");
                continue;
            } catch (NotValidOptionException e) {
                System.out.println(e.getMessage());
                continue;
            }
            if (option == 0) {
                System.out.println("커머스 플랫폼을 종료합니다.");
                break;
            } else if (option == 1) {
                System.out.println("[ 전자제품 카테고리 ]");
                System.out.println("1. 전체 상품 보기");
                System.out.println("2. 가격대별 필터링 (100만원 이하)");
                System.out.println("3. 가격대별 필터링 (100만원 초과)");
                System.out.println("0. 뒤로가기");
                try {
                    option = chooseOption(sc);
                    if (option < 1 || option > 3) {
                        throw new NotValidOptionException("유효한 값을 입력하세요");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("유효한 값을 입력하세요");
                } catch (NotValidOptionException e) {
                    System.out.println(e.getMessage());
                }
                if (option == 1) {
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
                        try {
                            option = chooseOption(sc);
                            if (option > 2 || option <= 0) {
                                throw new NotValidOptionException("유효한 값을 입력하세요");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("유효한 값을 입력하세요");
                            continue;
                        } catch (NotValidOptionException e) {
                            System.out.println(e.getMessage());
                            continue;
                        }
                        if (option == 1) {
                            System.out.println("장바구니에 추가할 상품의 개수를 입력하세요: " + "현재재고: " + product.getStock());
                            int num = 0;
                            try {
                                num = Integer.parseInt(sc.nextLine());
                                if (num <= 0) {
                                    throw new NotValidOptionException("0보다 큰 값을 입력해야합니다.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("유효한 값을 입력하세요");
                                continue;
                            } catch (NotValidOptionException e) {
                                System.out.println(e.getMessage());
                                continue;
                            }
                            try {
                                customer.addProductToWishList(product, num);
                                System.out.println(product.getName() + "가 장바구니에 추가되었습니다.");
                            } catch (NotEnoughStockException e) {
                                System.out.println(e.getMessage());
                                continue;
                            }
                        }
                    }
                } else if (option == 2) {
                    Category category = map.get("전자제품");
                    List<Product> filter = category.getProducts().stream().filter(p -> p.getPrice() <= 1000000).toList();
                    filter.stream().forEach(p -> System.out.println(p));
                    System.out.println();
                } else if (option == 3) {
                    Category category = map.get("전자제품");
                    List<Product> filter = category.getProducts().stream().filter(p -> p.getPrice() > 1000000).toList();
                    filter.stream().forEach(p -> System.out.println(p));
                    System.out.println();
                } else if (option == 0) {
                    continue;
                }
            } else if (option == 2) {
                System.out.println("[ 의류 카테고리 ]");
                System.out.println("1. 전체 상품 보기");
                System.out.println("2. 가격대별 필터링 (100만원 이하)");
                System.out.println("3. 가격대별 필터링 (100만원 초과)");
                System.out.println("0. 뒤로가기");
                try {
                    option = chooseOption(sc);
                    if (option < 1 || option > 3) {
                        throw new NotValidOptionException("유효한 값을 입력하세요");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("유효한 값을 입력하세요");
                } catch (NotValidOptionException e) {
                    System.out.println(e.getMessage());
                }
                if (option == 1) {
                    printProduct(map.get("의류"));
                    try {
                        option = chooseOption(sc);
                        if (option < 0 || option > map.get("의류").getProducts().size()) {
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
                        try {
                            option = chooseOption(sc);
                            if (option > 2 || option <= 0) {
                                throw new NotValidOptionException("유효한 값을 입력하세요");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("유효한 값을 입력하세요");
                            continue;
                        } catch (NotValidOptionException e) {
                            System.out.println(e.getMessage());
                            continue;
                        }
                        if (option == 1) {
                            System.out.println("장바구니에 추가할 상품의 개수를 입력하세요: " + "현재재고: " + product.getStock());
                            int num = 0;
                            try {
                                num = Integer.parseInt(sc.nextLine());
                                if (num <= 0) {
                                    throw new NotValidOptionException("0보다 큰 값을 입력해야합니다.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("유효한 값을 입력하세요");
                                continue;
                            } catch (NotValidOptionException e) {
                                System.out.println(e.getMessage());
                                continue;
                            }
                            try {
                                customer.addProductToWishList(product, num);
                                System.out.println(product.getName() + "가 장바구니에 추가되었습니다.");
                            } catch (NotEnoughStockException e) {
                                System.out.println(e.getMessage());
                                continue;
                            }
                        }
                    }
                } else if (option == 2) {
                    Category category = map.get("의류");
                    List<Product> filter = category.getProducts().stream().filter(p -> p.getPrice() <= 1000000).toList();
                    filter.stream().forEach(p -> System.out.println(p));
                    System.out.println();
                } else if (option == 3) {
                    Category category = map.get("의류");
                    List<Product> filter = category.getProducts().stream().filter(p -> p.getPrice() > 1000000).toList();
                    filter.stream().forEach(p -> System.out.println(p));
                    System.out.println();
                } else if (option == 0) {
                    continue;
                }
            } else if (option == 3) {
                System.out.println("[ 식품 카테고리 ]");
                System.out.println("1. 전체 상품 보기");
                System.out.println("2. 가격대별 필터링 (100만원 이하)");
                System.out.println("3. 가격대별 필터링 (100만원 초과)");
                System.out.println("0. 뒤로가기");
                try {
                    option = chooseOption(sc);
                    if (option < 1 || option > 3) {
                        throw new NotValidOptionException("유효한 값을 입력하세요");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("유효한 값을 입력하세요");
                } catch (NotValidOptionException e) {
                    System.out.println(e.getMessage());
                }
                if (option == 1) {
                    printProduct(map.get("식품"));
                    try {
                        option = chooseOption(sc);
                        if (option < 0 || option > map.get("식품").getProducts().size()) {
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
                        try {
                            option = chooseOption(sc);
                            if (option > 2 || option <= 0) {
                                throw new NotValidOptionException("유효한 값을 입력하세요");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("유효한 값을 입력하세요");
                            continue;
                        } catch (NotValidOptionException e) {
                            System.out.println(e.getMessage());
                            continue;
                        }
                        if (option == 1) {
                            System.out.println("장바구니에 추가할 상품의 개수를 입력하세요: " + "현재재고: " + product.getStock());
                            int num = 0;
                            try {
                                num = Integer.parseInt(sc.nextLine());
                                if (num <= 0) {
                                    throw new NotValidOptionException("0보다 큰 값을 입력해야합니다.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("유효한 값을 입력하세요");
                                continue;
                            } catch (NotValidOptionException e) {
                                System.out.println(e.getMessage());
                                continue;
                            }
                            try {
                                customer.addProductToWishList(product, num);
                                System.out.println(product.getName() + "가 장바구니에 추가되었습니다.");
                            } catch (NotEnoughStockException e) {
                                System.out.println(e.getMessage());
                                continue;
                            }
                        }
                    }
                } else if (option == 2) {
                    Category category = map.get("식품");
                    List<Product> filter = category.getProducts().stream().filter(p -> p.getPrice() <= 1000000).toList();
                    filter.stream().forEach(p -> System.out.println(p));
                    System.out.println();
                } else if (option == 3) {
                    Category category = map.get("식품");
                    List<Product> filter = category.getProducts().stream().filter(p -> p.getPrice() > 1000000).toList();
                    filter.stream().forEach(p -> System.out.println(p));
                    System.out.println();
                } else if (option == 0) {
                    continue;
                }
            } else if (option == map.size() + 1) {
                customer.checkWishList();
                System.out.println("1. 주문 확정   2.장바구니에서 상품 제거   3. 메인으로 돌아가기");
                try {
                    option = chooseOption(sc);
                    if (option < 1 || option > 3) {
                        throw new NotValidOptionException("유효한 값을 입력하세요");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("유효한 값을 입력하세요");
                } catch (NotValidOptionException e) {
                    System.out.println(e.getMessage());
                }
                if (option == 1) {
                    customer.purchaseWishList();
                    System.out.println();
                } else if (option == 2) {
                    System.out.println("삭제할 상품 이름 입력: ");
                    String name = sc.nextLine();
                    Product product = customer.getWishList().keySet().stream().filter(p -> p.getName().equals(name)).findAny().get();
                    customer.getWishList().remove(product);
                } else if (option == 3) {
                    continue;
                }
            } else if (option == map.size() + 2) {
                customer.getWishList().clear();
            } else if (option == 6) {
                String password;
                int cnt = 0;
                boolean isManager = false;
                while (cnt < 3) {
                    System.out.println("관리자 비밀번호를 입력해주세요: ");
                    password = getPassword(sc);
                    if (password.equals(ManagerInfo.MANAGER_PASSWORD)) {
                        isManager = true;
                        break;
                    } else {
                        cnt++;
                    }
                }
                if (isManager) {
                    while (true) {
                        printManagerOption();
                        try {
                            option = chooseOption(sc);
                            if (option > 4 || option < 0) {
                                throw new NotValidOptionException("유효한 값을 입력해주세요");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("유효한 값을 입력해주세요");
                        } catch (NotValidOptionException e) {
                            System.out.println(e.getMessage());
                        }
                        if (option == 1) {
                            addProductToCategory(sc);
                        } else if (option == 2) {
                            try {
                                modifyProduct(sc);
                            } catch (IllegalStateException e) {
                                System.out.println(e.getMessage());
                            } catch (NumberFormatException e) {
                                System.out.println("유효한 값을 입력하세요");
                            }
                        } else if (option == 3) {
                            try {
                                deleteProduct(sc);
                            } catch (NumberFormatException e) {
                                System.out.println("유효한 값을 입력하세요");
                            } catch (IllegalStateException | NotValidOptionException e) {
                                System.out.println(e.getMessage());
                            }
                        } else if (option == 4) {
                            printAllProductInfo();
                        } else if (option == 0) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public void printAllProductInfo() {
        for (Category category : map.values()) {
            System.out.println(category.getName());
            category.getProducts().stream().forEach(p -> System.out.println(p));
        }
    }

    public void deleteProduct(Scanner sc) {
        System.out.println("삭제할 상품 이름을 입력해주세요: ");
        String name = sc.nextLine();
        Product found = null;
        List<Product> list = null;
        for (Category category : map.values()) {
            list = category.getProducts();
            Optional<Product> first = list.stream().filter(element -> element.getName().equals(name)).findFirst();
            if (first.isPresent()) {
                found = first.get();
                break;
            }
        }

        if (found == null) {
            throw new IllegalStateException("삭제할 상품이 등록되지 않음");
        }

        System.out.println(found.getName() + " | " + found.getExplain() + " | " + found.getPrice() + "을 삭제하시겠습니까?");
        System.out.println("1. 예    2. 아니오");
        int option = chooseOption(sc);
        if (option > 2 || option < 1) {
            throw new NotValidOptionException("유효한 값을 입력해주세요");
        }

        if (option == 1) {
            list.remove(found);
            customer.getWishList().remove(found);
        }
    }

    public void modifyProduct(Scanner sc) {
        System.out.println("수정할 상품명을 입력해주세요: ");
        String name = sc.nextLine();
        Product found = null;
        for (Category category : map.values()) {
            List<Product> list = category.getProducts();
            Optional<Product> first = list.stream().filter(element -> element.getName().equals(name)).findFirst();
            if (first.isPresent()) {
                found = first.get();
                break;
            }
        }

        if (found == null) {
            throw new IllegalStateException("수정할 상품이 등록되지 않음");
        }
        printModifyOption();
        int option = 0;
        try {
            option = chooseOption(sc);
            if (option <= 0 || option > 3) {
                throw new NotValidOptionException("유효한 값을 입력하세요");
            }
        } catch (NumberFormatException e) {
            System.out.println("유효한 값을 입력하세요");
        } catch (NotValidOptionException e) {
            System.out.println(e.getMessage());
        }

        if (option == 1) {
            int oldPrice = found.getPrice();
            System.out.println("현재 가격: " + oldPrice + "원");
            System.out.println("새로운 가격을 입력해주세요: ");
            String str = sc.nextLine();
            int newPrice = Integer.parseInt(str);
            found.setPrice(newPrice);

            System.out.println();

            System.out.println(found.getName() + "의 가격이 " + oldPrice + "원 -> " + newPrice + "원으로 수정되었습니다.");
        } else if (option == 2) {
            String oldExplain = found.getExplain();
            System.out.println("현재 설명: " + oldExplain);
            System.out.println("새로운 설명을 입력해주세요: ");
            String newExplain = sc.nextLine();
            found.setExplain(newExplain);

            System.out.println();

            System.out.println(found.getName() + "의 설명이 " + oldExplain + " -> " + newExplain + "으로 수정되었습니다.");
        } else if (option == 3) {
            int oldStock = found.getStock();
            System.out.println("현재 재고: " + oldStock);
            System.out.println("새로운 재고를 입력해주세요: ");
            String str = sc.nextLine();
            int newStock = Integer.parseInt(str);
            found.setStock(newStock);

            System.out.println();

            System.out.println(found.getName() + "의 재고가 " + oldStock + " -> " + newStock + "으로 수정되었습니다.");
        }

    }

    private void printModifyOption() {
        System.out.println("수정할 항목을 선택해주세요: ");
        System.out.println("1. 가격");
        System.out.println("2. 설명");
        System.out.println("3. 재고수량");
    }

    public void addProductToCategory(Scanner sc) {
        System.out.println("어느 카테고리에 상품을 추가하시겠습니까?");
        HashMap<Integer, String> opMap = new HashMap<>();
        int op = 1;
        int option = 0;
        for (Map.Entry<String, Category> entry : map.entrySet()) {
            System.out.println(op + ". " + entry.getKey());
            opMap.put(op, entry.getKey());
            op++;
        }
        try {
            option = chooseOption(sc);
            if (option > map.size()) {
                throw new NotValidOptionException("유효한 값을 입력하세요");
            }
        } catch (NumberFormatException e) {
            System.out.println("유효한 값을 입력하세요");
        } catch (NotValidOptionException e) {
            System.out.println(e.getMessage());
        }

        try {
            addProductToCategoryHelper(opMap, option, sc);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    public void addProductToCategoryHelper(HashMap<Integer, String> opMap, int op, Scanner sc) {
        System.out.println("[ " + opMap.get(op) + " 카테고리에 상품 추가 ]");
        System.out.print("상품명을 입력해주세요: ");
        String name = sc.nextLine();
        System.out.print("가격을 입력해주세요: ");
        int price = sc.nextInt();
        sc.nextLine();
        System.out.print("상품 설명을 입력해주세요: ");
        String explain = sc.nextLine();
        System.out.print("재고 수량을 입력해주세요: ");
        int stock = sc.nextInt();
        sc.nextLine();

        System.out.println(name + " | " + price + "원 | " + explain + " | " + "재고: " + stock + "개 위 정보로 상품을 추가하시겠습니까?");
        System.out.println("1. 확인   2. 취소");
        int choice = sc.nextInt();
        sc.nextLine();
        if (choice == 1) {
            List<Product> products = map.get(opMap.get(op)).getProducts();
            Product product = new Product(name, price, explain, stock);
            for (Category category : map.values()) {
                category.getProducts().stream().filter(p -> p.getName().equals(name)).findAny().ifPresent(v -> {
                    throw new IllegalStateException("동일한 이름의 상품이 존재함");
                });
            }
            products.add(product);
            System.out.println("상품이 성공적으로 추가되었습니다!");
        }
    }

    public void printManagerOption() {
        System.out.println("[ 관리자 모드 ]");
        System.out.println("1. 상품 추가");
        System.out.println("2. 상품 수정");
        System.out.println("3. 상품 삭제");
        System.out.println("4. 전체 상품 현황");
        System.out.println("0. 메인으로 돌아가기");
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
        idx = 1;
        System.out.println("[ 실시간 커머스 플랫폼 메인 ]");
        printCategory();
        System.out.println("0. 종료     | 프로그램 종료");
        if (!customer.getWishList().isEmpty()) {
            System.out.println("[ 주문 관리 ]");
            System.out.println(idx++ + ". 장바구니 확인  | 장바구니를 확인 후 주문합니다.");
            System.out.println(idx++ + ". 주문 취소  | 진행중인 주문을 취소합니다.");
        }
        System.out.println("6. 관리자 모드");
    }

    private void printCategory() {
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

    private String getPassword(Scanner sc) {
        return sc.nextLine();
    }
}
