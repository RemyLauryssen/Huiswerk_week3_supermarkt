import java.util.Objects;

public class Customer {
    public String name;
    public SuperMarket superMarket;

    public Customer(String name) {
        this.name = name;
    }

    public void goToSuperMarket(SuperMarket superMarket) {
        this.superMarket = superMarket;
    }

    public void buyItem(String productName, int amount) {

        if (superMarket == null) {
            System.out.println("Please first select a supermarket to visit.");
            return;
        }
        for (Product product : superMarket.products) {
            if (product.name.equalsIgnoreCase(productName)) {
                superMarket.buyItem(product, amount);
                return;
            }
        }
        System.out.println(superMarket.name + " does not sell " + productName);
    }
}