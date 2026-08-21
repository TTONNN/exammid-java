package asd;

public class InventoryCart {
    private Product[] products;
    private int count;

    public InventoryCart(int size) {
        products = new Product[size];
        count = 0;
    }

    public void add(Product p) {
        if (count < products.length) {
            products[count] = p;
            count++;
        }
    }

    public Product getProduct() {
        if (count == 0) {
            return null;
        }

        Product p = products[0];

        for (int i = 0; i < count - 1; i++) {
            products[i] = products[i + 1];
        }

        products[count - 1] = null;
        count--;

        return p;
    }

    public Product[] getAllProduct() {
        Product[] list = new Product[count];

        for (int i = 0; i < count; i++) {
            list[i] = products[i];
        }

        count = 0;

        return list;
    }

    public boolean isEmpty() {
        return count == 0;
    }
}
