package model;

public class Product {
    private int id;
    private String name;
    private Amount publicPrice;
    private Amount wholesalerPrice;
    private boolean available;
    private int stock;
    private static int totalProducts;
    static private int cP = 1;

    public Product( String name, Amount publicPrice, Amount wholesalerPrice, boolean available, int stock) {
        this.id = cP++;
        this.name = name;
        this.publicPrice = publicPrice;
        this.wholesalerPrice = wholesalerPrice;
        this.available = available;
        this.stock = stock;
    }



    static double EXPIRATION_RATE = 0.60;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Amount getPublicPrice() {
        return publicPrice;
    }

    public void setPublicPrice(Amount publicPrice) {
        this.publicPrice = publicPrice;
    }

    public Amount getWholesalerPrice() {
        return wholesalerPrice;
    }

    public void setWholesalerPrice(Amount wholesalerPrice) {
        this.wholesalerPrice = wholesalerPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public static int getTotalProducts() {
        return totalProducts;
    }

    public static void setTotalProducts(int totalProducts) {
        Product.totalProducts = totalProducts;
    }

 
    public void expire() {
        EXPIRATION_RATE = 0.2;
        this.getPublicPrice().setValue(this.getPublicPrice().getValue() * EXPIRATION_RATE);
    }

    @Override
    public String toString() {
        return "Product{" + "id=" + id + ", name=" + name + ", publicPrice=" + publicPrice.getValue() + ", wholesalerPrice=" + wholesalerPrice.getValue() + ", available=" + available + ", stock=" + stock + '}';
    }
    
    

}
