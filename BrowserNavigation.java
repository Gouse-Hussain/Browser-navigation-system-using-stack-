import java.util.Stack;
import java.util.Scanner;

class BrowserNavigation {
    public static void main(String[] args) {
        Stack<String> back = new Stack<>();
        Stack<String> forward = new Stack<>();
        Scanner sc = new Scanner(System.in);

        String current = "Home";  
        int choice;

        do {
            System.out.println("\nCurrent Page: " + current);
            System.out.println("1. Visit New Page");
            System.out.println("2. Back");
            System.out.println("3. Forward");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 
            if (choice == 1) {
                System.out.print("Enter Page Name: ");
                String page = sc.nextLine();
                back.push(current);
                current = page;
                forward.clear();
            } 
            else if (choice == 2) {
                if (!back.isEmpty()) {
                    forward.push(current);
                    current = back.pop();
                } else {
                    System.out.println("No previous page!");
                }
            } 
            else if (choice == 3) {
                if (!forward.isEmpty()) {
                    back.push(current);
                    current = forward.pop();
                } else {
                    System.out.println("No forward page!");
                }
            }
        } while (choice != 4);

        System.out.println("Browser closed.");
        sc.close();
    }
}