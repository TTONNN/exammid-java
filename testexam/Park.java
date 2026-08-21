package testexam;
import java.util.Scanner;


import java.util.ArrayList;

public class Park {
    private ArrayList<Ticket>tickets;
    private Scanner sc;

    public Park(){
        tickets = new ArrayList<>();
        sc = new Scanner(System.in);
    }
public void addTicket(Ticket newTicket) {
    for (Ticket t : tickets) {
        if (t.getID().equalsIgnoreCase(newTicket.getID())) {
            t.setCountTicket(t.getCountTicket() + newTicket.getCountTicket());
            return; // เจอ ID ซ้ำ ให้บวกจำนวนเพิ่ม แล้วจบทำงานทันที
        }
    }
    tickets.add(newTicket); // ไม่ซ้ำ ค่อยเพิ่มตั๋วใหม่
}
    public void addTicket(){
        System.out.println("Enter ID:");
        String id = sc.nextLine();
        System.out.println("Enter Name:");
        String name = sc.nextLine();
        System.out.println("Enter Price:");
        double price = sc.nextDouble();
        System.out.println("Enter Count:");
        int countTicket = sc.nextInt();
        sc.nextLine();
        for (Ticket t : tickets) {
        if (t.getID().equalsIgnoreCase(id)) {
            t.setCountTicket(t.getCountTicket() + countTicket);
            System.out.println("Added Ticket !");
            return;
        }
    }

        Ticket t = new Ticket(id,name,price,countTicket);

        tickets.add(t);

        System.out.println("Added Ticket !");
    }
    public void ShowAllTicket(){
        for(Ticket t : tickets){
            t.displayInfo();
        }
    }
    public void SearchTicket(){
        System.out.println("Enter Ticket ID:");
        String id = sc.nextLine();

        boolean found = false;

        for(Ticket t : tickets){
            if (t.getID().equals(id)){
                t.displayInfo();
                found = true;
                break;               
            }
        }
        if(found == false){
            System.out.println("Ticket not found");
        }
    }
    public void buyTicket(){
        System.out.println("Enter ID For buy:");
        String id = sc.nextLine();
        System.out.println("Enter count Ticket:");
        int count = sc.nextInt();
        sc.nextLine();

        for (Ticket t: tickets){
            if(t.getID().equals(id)){
                if(t.getCountTicket() >= count){
                    t.setCountTicket(t.getCountTicket()- count);
                    double total = count * t.getPrice();
                    System.out.println("Purches Success");
                    System.out.println("Total"+total+"bath");
                }
                else{
                    System.out.println("no enought ticket ");
                }
                return;
            }
            
        }
        System.out.println("ticket not found");
    }
}
