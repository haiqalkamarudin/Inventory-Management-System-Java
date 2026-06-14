import java.util.Scanner;

class UserInterface {

    public void usrInterface() {
        
        System.out.println("=============================");
        System.out.println("|   Welcome to FDKz Store   |");
        System.out.println("|     Electronic Store      |");
        System.out.println("=============================\n\n");
        int access = 0;
        while (true) {
            try {
                System.out.println("Do you want to proceed to store page?\n");
                System.out.println("Enter Value 1 to proceed");
                System.out.println("Enter Value 0 to exit");
                Scanner sc = new Scanner(System.in);
                access = sc.nextInt();
                if (access == 1 || access == 0) {
                    break;
                } else {
                    System.out.println("Please enter 1 or 0");
                    System.out.println("=============================\n");
                }
            } catch (Exception a) {
                System.out.println("Only 1 or 0 is acceptable");
                System.out.println("=============================\n");
            }
        }
        if (access == 1) {
            System.out.println("Product");
            System.out.println("--------\n");
            System.out.println("1. Laptop");
            System.out.println("2. Phone");
        } else {
            System.exit(access);
        }
    }
}
