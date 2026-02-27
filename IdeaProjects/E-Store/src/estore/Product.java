package estore;

public class Product {

    private String productName;
    private String productId;
    private int price;
    private String productDescription;
    private ProductCategory productCategory;

             Product(String productId, ProductCategory productCategory, String productDescription, int price, String productName) {
        this.productId = productId;
        this.productCategory = productCategory;
        this.productDescription = productDescription;
        this.price = price;
        this.productName = productName;
    }
}
