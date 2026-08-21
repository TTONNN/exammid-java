package testexam;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Park park = new Park();
        // [ผิดจุดที่ 1 แก้ไข]: ลบปีกกาปิด } ตรงนี้ออก เพื่อให้โค้ดด้านล่างอยู่ใน main method

        // เรียกใช้ addTicket(Ticket t) เพื่อเพิ่มตั๋วเริ่มต้น
        park.addTicket(new Ticket("T001", "Adult", 500, 100));
        park.addTicket(new Ticket("T002", "Child", 300, 100));
        park.addTicket(new Ticket("T003", "VIP", 1000, 50));

        int choice;
        do {
            System.out.println("\n===== FUNLAND =====");
            System.out.println("1. Add Ticket");
            System.out.println("2. Show All Tickets");
            System.out.println("3. Search Ticket");
            System.out.println("4. Buy Ticket");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            
            
            // [ผิดจุดที่ 2 แก้ไข]: เติม . และ () ให้เป็น sc.nextInt()
            choice = sc.nextInt();
            
            // [ผิดจุดที่ 3 เพิ่มเติม]: เพิ่ม sc.nextLine() เพื่อล้างค่า Enter ค้างใน Buffer
            sc.nextLine();

            if (choice == 1) {
                park.addTicket();
            } else if (choice == 2) {
                park.ShowAllTicket();
            } else if (choice == 3) {
                park.SearchTicket();
            } else if (choice == 4) {
                park.buyTicket();
            } else if (choice == 5) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Error");
            }
        } while (choice != 5);

        sc.close();
    } // [ย้ายมาปิดตรงนี้]: ปีกกาปิดของ method main

} // [ผิดจุดที่ 4 แก้ไข]: เพิ่มปีกกาปิดของ class Main