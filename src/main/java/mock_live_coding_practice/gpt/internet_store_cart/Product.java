package mock_live_coding_practice.gpt.internet_store_cart;

public class Product {
    private final String name;
    private final double price;

    public Product(String name, double price){
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name of a product can not be null or blank");
        if (price < 0) throw new IllegalArgumentException("Price of a product can not be negative");
        if (!Double.isFinite(price))  throw new IllegalArgumentException("Price of a product can not be infinite or NaN");

        this.name = name;
        this.price = price;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }
}
