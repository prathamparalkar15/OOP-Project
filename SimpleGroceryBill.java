import java.util.Scanner;

class Item {
    String name;
    double price;
    int qty;
    Item(String name, double price, int qty) {
        this.name = name;
        this.price = price;
        this.qty = qty;
    }
    double getTotal() {
        return price * qty;
    }
}
public class SimpleGroceryBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double grandTotal = 0;
        System.out.println("=== SIMPLE GROCERY BILL GENERATOR ===");
        while (true) {
            System.out.print("\nEnter item name: ");
            String name = sc.nextLine();
            System.out.print("Enter price: ");
            double price = sc.nextDouble();
            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();
            sc.nextLine();  
            Item item = new Item(name, price, qty);
            grandTotal += item.getTotal();
            System.out.println("Added: " + item.name + " x" + item.qty + " = ₹" + item.getTotal());
            System.out.print("Add another item? (yes/no): ");
            String ans = sc.nextLine();
            if (ans.equalsIgnoreCase("no")) {
                break;
            }
        }
        System.out.println("\n---------------------------------");
        System.out.println("Grand Total = ₹" + grandTotal);
        System.out.println("Thank you for shopping!");
        System.out.println("---------------------------------");
    }
}
