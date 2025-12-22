import java.util.Objects;

public class Product {
    private String name;
    private int price;
    private String explain;
    private int stock;

    public Product(String name, int price, String explain, int stock) {
        this.name = name;
        this.price = price;
        this.explain = explain;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public String getExplain() {
        return explain;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setExplain(String explain) {
        this.explain = explain;
    }

    public boolean haveEnoughStock(int num) {
        return stock >= num;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", explain='" + explain + '\'' +
                ", stock=" + stock +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return price == product.price && stock == product.stock && Objects.equals(name, product.name) && Objects.equals(explain, product.explain);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, explain, stock);
    }
}
