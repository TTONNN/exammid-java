package lab4;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Product[] products = new Product[5];

        products[0] = new Product(0, "Mama", 5.5);
        products[1] = new Product(10, "Lays", 10.5);
        System.out.println("======= Enter Products detail ========");

        int[] code = {20, 30, 40};

        for (int i=2; i<5; i++) {
            System.out.println("Product code " + code[i - 2]);
            System.out.print("Name : ");
            String name = sc.next();
            System.out.print("Price : ");
            double price = sc.nextDouble();
            products[i] = new Product(code[i - 2], name, price);
     }

        System.out.println();
        System.out.println("========== List of Products =======");

        for (int i= 0; i< products.length; i++) {
            System.out.println("Product code " + products[i].getCode());
            System.out.println("Name : "+products[i].getName() + " , Price : "+products[i].getPrice());
    }

    double total = 0;
    System.out.println();
    System.out.println("===== What do you want to buy? =====");

        while (true) {
            System.out.print("Enter product code (-1 to exit): ");
            int buyCode = sc.nextInt();

            if (buyCode == -1) {
                break;
            }

            boolean found = false;
            for (int i =0; i< products.length; i++) {
                if (buyCode == products[i].getCode()) {
                    System.out.print("Amount of " + products[i].getName() + " : ");
                    int amount = sc.nextInt();
                    total = total+(products[i].getPrice() *amount);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Product not found");
            }
    }
        System.out.println("--------------------------");
        System.out.println("You have to pay "+ total +" Bath");

    }
}