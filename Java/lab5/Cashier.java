package lab5;

public class Cashier {
    private String name;

    public Cashier(String name) {
        this.name = name;
    }

    public void printReceipt(InventoryCart cart) {
        double total = 0;

        Product[] uniqueProducts = new Product[100];
        int[] Entity = new int[100];
        int uniqueCount = 0;

        while (!cart.isEmpty()) {
            Product pr = cart.getProduct();
            boolean found = false;

            for (int i = 0; i < uniqueCount; i++) {
                Product p = uniqueProducts[i];
                if (p.getName().equals(pr.getName()) && 
                    p.getPrice() == pr.getPrice() && 
                    p.getWeight() == pr.getWeight() && 
                    p.getVolumn() == pr.getVolumn()) {
                    
                    Entity[i]++;
                    found = true;
                    break;
                }
            }

            if (!found) {
                uniqueProducts[uniqueCount] = pr;
                Entity[uniqueCount] = 1;
                uniqueCount++;
            }
        }


        System.out.println("Pumpkin Shop (" + name + ")\n");

        for (int i = 0; i < uniqueCount; i++) {
            Product pr = uniqueProducts[i];
            int qty = Entity[i];
            double itemTotal = pr.getPrice() * qty;
            total += itemTotal;

            String spec = "";
            if (pr.getVolumn() > 0) {
                spec = pr.getVolumn() + " CC";
            } else if (pr.getWeight() > 0) {
                spec = pr.getWeight() + " Gram";
            }

            System.out.println(qty + " x " + pr.getName() + " " + spec + "\t" + (int)itemTotal);
        }

        System.out.println("-------------------------------------");
        System.out.println("Total\t\t" + (int)total + " $");
    }
}