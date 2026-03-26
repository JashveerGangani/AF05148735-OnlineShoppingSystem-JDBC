package OnlineShoppingSystem;

import java.util.Scanner;

public class UserMenu {

    public void start() {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        while (true) {
            System.out.println("\n===== ONLINE SHOPPING =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Add to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Generate Bill");
            System.out.println("6. Delete Product");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Stock: ");
                    int qty = sc.nextInt();

                    dao.addProduct(name, price, qty);
                    break;

                case 2:
                    dao.viewProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int q = sc.nextInt();

                    dao.addToCart(id, q);
                    break;

                case 4:
                    dao.viewCart();
                    break;

                case 5:

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String cname = sc.nextLine();

                    System.out.println("1. Cash\n2. UPI\n3. Card");
                    int pm = sc.nextInt();

                    String payment = (pm == 1) ? "Cash" :
                                     (pm == 2) ? "UPI" : "Card";

                    dao.generateBill(cname, payment);
                    break;
                    
                case 6:
                    System.out.print("Enter Product ID: ");
                    int did = sc.nextInt();

                    dao.deleteProduct(did);
                    break;
                    
                    
                case 7:
                    System.out.println("Thank You!");
                    System.exit(0);
            }
        }
    }
}