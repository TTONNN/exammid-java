package lab5;

public class InventoryCart {
    private Product[] list;
    private int count;

    public InventoryCart(int bag) {
        list = new Product[bag];
        count = 0;
    }

    public void add(Product p) {
        if (count < list.length) {
            list[count] = p;
            count++;
        }
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public Product getProduct() {
        if (isEmpty()) {
            return null;
        }
        Product p = list[0];
        for (int i = 0; i < count - 1; i++) {
            list[i] = list[i + 1];
        }
        list[count - 1] = null;
        count--;
        return p;
    }
}