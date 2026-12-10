package mock_live_coding_practice.gpt.internet_store_cart;

public class Main {
    /*
    \Requirements: be able to add, delete products from cart, change amount of products in a cart,  calculate total price and display its contents, remove product when its quantity reaches zero.
    Internet store cart has a list of products(name, price)
    Constraints:

    \Entities State and Behavior:
    Shopping cart: Map<Product, Integer> cart;  void addProduct(Product product); void deleteProduct(Product product); void changeQuantity(Product product, boolean isIncreasing); double calculateTotal(); void printContents();
    Product: String name; double price;

    /Relationships: Shopping cart has a product;

    /Design:

    private final Map<Product, quantity> cart; Map<Product, quantity> getProducts();
    product can not be null -> IllegalArgumentException
    final private name; final private price; getName(); getPrice();
    name can not be null or empty;
    price can not be negative or NaN и бесконечная цена;
    changeQuantity cheks if the quantity = 0 -> delete product from shopping cart;
    если товара нет в корзине while decrease -> IllegalArgumentException("Product is not in the shopping cart")
    formula for total amount (price * quantity) + rest of a products(price * quantity);
    */

    public static void main(String[] args) {
        ShoppingCart sc = new ShoppingCart();
        Product phone = new Product("Phone", 500.0);
        Product accessors = new Product("Case", 20.0);
        Product charger = new Product("Charger", 30.0);

        sc.addProduct(phone);
        sc.addProduct(accessors);
        sc.addProduct(accessors);
        sc.addProduct(charger);

        sc.printContents();
        System.out.println("Total: $" + sc.calculateTotal());

        sc.deleteProduct(charger);
        sc.printContents();

        sc.changeQuantity(phone, true);
        sc.printContents();
        System.out.println("Total(after phone increment): $" + sc.calculateTotal());

        sc.changeQuantity(phone, false);
        sc.printContents();
        System.out.println("Total(after phone decrement): $" + sc.calculateTotal());

        sc.changeQuantity(phone, false);
        sc.printContents();
        System.out.println("Total(after phone decrement): $" + sc.calculateTotal());
    }
}
