package mock_live_coding_practice.gpt.internet_store_cart;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private final Map<Product, Integer> cart;

    public ShoppingCart(){
        cart = new HashMap<>();
    }

    private void validateProduct(Product product){
        if (product == null) throw new IllegalArgumentException("Product can not be null");
    }
    public void addProduct(Product product){
        validateProduct(product);
        cart.put(product, cart.getOrDefault(product, 0) + 1);
    }

    public void deleteProduct(Product product){
        validateProduct(product);
        cart.remove(product);
    }

    public void changeQuantity(Product product, boolean isIncreasing){
        validateProduct(product);
        if (!cart.containsKey(product)) throw new IllegalArgumentException("Product is not in the shopping cart");

        cart.compute(product, (p, value) -> value + (isIncreasing ? 1 : -1));

        if(cart.get(product).equals(0)) cart.remove(product);
    }

    public double calculateTotal(){
        double total = 0;

        for (Map.Entry<Product, Integer> entry : cart.entrySet()){
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    public void printContents(){
        cart.forEach((k,v)-> {
            System.out.println(k.getName() + " - $" + k.getPrice() + " x " + v);;
        });
    }
}
