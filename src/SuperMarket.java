import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SuperMarket {
    String name;
    List<Product> products;


    public SuperMarket(String name, List<Product> products) {
        this.name = name;
        this.products = Objects.requireNonNullElseGet(products, ArrayList::new);
    }

    public void buyItem(Product product, int amount) {
        if (amount <= product.amount) {
            product.amount -= amount;
            System.out.println("You bought " + amount + " " + product.name + " for " + product.price * amount + " euros.");
//            System.out.println("New stock: " + product.amount);
        } else {
            System.out.println("You cannot buy " + amount + " " + product.name + ", we only have " + product.amount + " " + product.name + " in stock.");
        }
    }

    public void restockItem(String productName, int amount) {
        for (Product product : this.products) {
            if (product.name.equalsIgnoreCase(productName)) {
                product.amount += amount;
                return;
            } else {
                System.out.println("This item cannot be restocked, because " + productName + " is not available at " + this.name + ". Please try again.");
            }
        }
    }
}
