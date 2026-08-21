package lab5;

public class Product {
    protected String code;
    protected String name;
    protected double price;
    protected int weight;
    protected int volumn;

    public Product(String code, String name, double price, int weight, int volumn) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.weight = weight;
        this.volumn = volumn;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getWeight() {
        return weight;
    }

    public int getVolumn() {
        return volumn;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setVolumn(int volumn) {
        this.volumn = volumn;
    }
}