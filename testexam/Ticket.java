package testexam;

public class Ticket {
    private String ID;
    private String Name;
    private double price;
    private int CountTicket;

    public Ticket(String ID , String Name, double price,int CountTicket){
        this.ID = ID;
        this.Name = Name;
        this.price = price;
        this.CountTicket = CountTicket;

    }
    public String getID() {
        return ID;
    }
    public String getName() {
        return Name;
    }
    public double getPrice() {
        return price;
    }
    public int getCountTicket() {
        return CountTicket;
    }
    public void setCountTicket(int countTicket) {
        CountTicket = countTicket;
    }
    public void displayInfo(){
        System.out.println(ID+"|"+Name+"|"+price+"|"+CountTicket);
    }
}
