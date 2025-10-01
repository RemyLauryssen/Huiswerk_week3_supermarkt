import java.util.*;

public class Main {
    public static void main(String[] args) {
        Product salmon = new Product("salmon", 4.5, 30);
        Product yoghurt = new Product("yoghurt", 1.15, 80);
        Product beer = new Product("beer", 7.5, 50);
        Product pizza = new Product("pizza", 3.5, 60);
        Product pasta = new Product("pasta", 3.15, 120);
        Product vegetables = new Product("vegetables", 4, 150);
        Product milk = new Product("milk", 1.35, 75);
        Product hazelnuts = new Product("hazelnuts", 3.45, 40);
        Product chocolate = new Product("chocolate", 1.80, 250);
        Product biscuits = new Product("biscuits", 1.55, 90);
        Product shampoo = new Product("shampoo", 3.75, 290);
        Product shrimp = new Product("shrimp", 6.30, 140);

        ArrayList<Product> productsHalbertEijn = new ArrayList<>();
        productsHalbertEijn.add(salmon);
        productsHalbertEijn.add(yoghurt);
        productsHalbertEijn.add(beer);
        productsHalbertEijn.add(pizza);
        ArrayList<Product> productsDumbo = new ArrayList<>();
        productsDumbo.add(pasta);
        productsDumbo.add(vegetables);
        productsDumbo.add(milk);
        productsDumbo.add(hazelnuts);
        ArrayList<Product> productsCaldi = new ArrayList<>();
        productsCaldi.add(chocolate);
        productsCaldi.add(biscuits);
        productsCaldi.add(shampoo);
        productsCaldi.add(shrimp);

        SuperMarket halbertEijn = new SuperMarket("Halbert Eijn", productsHalbertEijn);
        SuperMarket dumbo = new SuperMarket("Dumbo", productsDumbo);
        SuperMarket caldi = new SuperMarket("Caldi", productsCaldi);


        Map<String, SuperMarket> superMarketMap = new HashMap<>();
        superMarketMap.put("halbert eijn", halbertEijn);
        superMarketMap.put("dumbo", dumbo);
        superMarketMap.put("caldi", caldi);

        Customer customer = new Customer("Piet Pietersen");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nWhat would you like to do?");
            System.out.println("1 - Pick a supermarket");
            System.out.println("2 - Buy a product");
            System.out.println("3 - Restock a product");
            System.out.println("4 - Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Which supermarket would you like to visit?");
                    System.out.println("Pick one of the following:");
                    System.out.println("- Halbert Eijn");
                    System.out.println("- Dumbo");
                    System.out.println("- Caldi");
                    String superMarketChoice = scanner.nextLine().trim().toLowerCase();

                    SuperMarket superMarket = superMarketMap.getOrDefault(superMarketChoice, halbertEijn);
                    customer.goToSuperMarket(superMarket);
                    break;

                case 2:
                    if (customer.superMarket == null) {
                        System.out.println("Please pick a supermarket first.");
                        break;
                    }
                    System.out.println("Which product would you like to buy from " + customer.superMarket.name + "?");
                    String name = scanner.nextLine().trim().toLowerCase();
                    System.out.println("How many would you like to buy?");
                    int amount = scanner.nextInt();
                    scanner.nextLine();
                    customer.buyItem(name, amount);
                    break;
                case 3:
                    System.out.println("Which supermarket would you like to restock?");
                    System.out.println("Pick one of the following:");
                    System.out.println("- Halbert Eijn");
                    System.out.println("- Dumbo");
                    System.out.println("- Caldi");
                    superMarketChoice = scanner.nextLine().trim().toLowerCase();
                    superMarket = superMarketMap.getOrDefault(superMarketChoice, halbertEijn);

                    System.out.println("Which product would you like to restock in " + superMarket.name + "?");
                    name = scanner.nextLine();
                    System.out.println("How many products would you like to add?");
                    amount = scanner.nextInt();
                    scanner.nextLine();
                    superMarket.restockItem(name, amount);
                    break;

                case 4:
                    System.out.println("Thank you for using our supermarket services!");
                    return;

                default:
                    System.out.println("This input is not valid. Please try again!");
                    break;
            }

        }
    }
}