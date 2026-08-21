package asd;

public class Cashier {
    private String name;

    public Cashier(String name) {
        this.name = name;
    }

    public void printReceipt(InventoryCart cart) {
        double total = 0;

        System.out.println("Pumpkin Shop (" + name + ")");

        while (!cart.isEmpty()) {
            Product p = cart.getProduct();

            System.out.println("1 x " + p.getName() + " (" + p.getCode() + ") " + p.getPrice());

            total += p.getPrice();
        }

        System.out.println("----------------");
        System.out.println("Total " + total + " $");
    }
}
