import java.util.*;
import java.io.*;

public class AddInventory extends Display {

    public void AddProduct() {
        PrintWriter outfile;
        Scanner sc = new Scanner(System.in);

        List<Laptop> LaptopList = new ArrayList<>();
        List<Phone> PhoneList = new ArrayList<>();
        
        for(int i =0;i>-1;i++){
        
        System.out.println("Enter 1 for Laptop: ");
        System.out.println("Enter 2 for Phone: ");
        System.out.println("Enter 3 for Main Menu: ");
        int choose = sc.nextInt();
        sc.nextLine();

        switch(choose){
            case 1:
                while (true) {
                    System.out.print("Enter the Brand: ");
                    String brand = sc.nextLine();
                    System.out.print("Enter the Modal: ");
                    String Model = sc.nextLine();
                    System.out.print("Enter the Processor: ");
                    String Processor = sc.nextLine();
                    System.out.print("Enter the GPU: ");
                    String GPU = sc.nextLine();

                    double price = 0;
                    try {
                        System.out.print("Enter the Price: ");
                        price = sc.nextDouble();
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter the price in the correct format.");
                        sc.nextLine(); // Consume the invalid input.
                        continue; // Continue to the next iteration of the loop.
                    }

                    int count = 0;
                    try {
                        System.out.print("Enter the quantity of the product: ");
                        count = sc.nextInt();
                        sc.nextLine();

                    } catch (InputMismatchException e) {
                        System.out.println("Please enter a valid integer for the quantity.");
                        sc.nextLine(); // Consume the invalid input.
                        continue; // Continue to the next iteration of the loop.
                    }

                    LaptopList.add(new Laptop(brand, Model, price, count,Processor,GPU));

                    System.out.println("Do you want to edit the Product ?");
                    System.out.println("1. Edit   2.Continue");
                    int edit = sc.nextInt();
                    sc.nextLine();

                    if(edit== 1){

                        System.out.print("Enter the new Brand: ");
                        brand = sc.nextLine();
                        System.out.print("Enter the new Model: ");
                        Model = sc.nextLine();
                        System.out.print("Enter the new Price: ");
                        price = sc.nextDouble();
                        System.out.print("Enter the new count: ");
                        count = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter the new Processor: ");
                        Processor = sc.nextLine();
                        System.out.print("Enter the new GPU: ");
                        GPU = sc.nextLine();
                        for (Laptop laptop : LaptopList) {
                        laptop.setBrand(brand);
                        laptop.setModel(Model);
                        laptop.setPrice(price);
                        laptop.setCount(count);
                        laptop.setProcessor(Processor);
                        laptop.setGPU(GPU);
    
                        }
                    } else{break;}

                    System.out.print("Enter 1 to add more items, 2 to return to the product list: ");
                    int exit = sc.nextInt();
                    sc.nextLine();

                    System.out.println("\n\n");
                    if (exit == 2) {
                        break;
                    }
                    

                 }

                 try {
                    outfile = new PrintWriter(new File("Laptop.txt"));
                    for (Laptop laptop : LaptopList) {
                        outfile.print(laptop.getBrand() + "|");
                        outfile.print(laptop.getModel() + "|");
                        outfile.print(laptop.getProcessor() + "|");
                        outfile.print(laptop.getGPU() + "|");
                        outfile.print(laptop.getPrice() + "|");
                        outfile.print(laptop.getCount());
                        outfile.println();
                    }
                    outfile.close();
                } catch (FileNotFoundException ex) {
                    System.out.println("File Laptop.txt is not found");
                }

            break;

            case 2:
            while (true) {
                
                System.out.print("Enter the Brand: ");
                String brand = sc.nextLine();
                System.out.print("Enter the Modal: ");
                String Model = sc.nextLine();
                System.out.print("Enter the Chipset: ");
                String Chipset = sc.nextLine();

                double price = 0;
                try {
                    System.out.print("Enter the Price: ");
                    price = sc.nextDouble();
                } catch (InputMismatchException e) {
                    System.out.println("Please enter the price in the correct format.");
                    sc.nextLine(); // Consume the invalid input.
                    continue; // Continue to the next iteration of the loop.
                }

                int count = 0;
                try {
                    System.out.print("Enter the quantity of the product: ");
                    count = sc.nextInt();
                    sc.nextLine();
                } catch (InputMismatchException e) {
                    System.out.println("Please enter a valid integer for the quantity.");
                    sc.nextLine(); // Consume the invalid input.
                    continue; // Continue to the next iteration of the loop.
                }

                PhoneList.add(new Phone(brand, Model, price, count,Chipset));


                System.out.println("Do you want to edit the Product ?");
                System.out.println("1. Edit   2.Continue");
                int edit = sc.nextInt();
                sc.nextLine();

                if(edit== 1){

                    System.out.print("Enter the new Brand: ");
                    brand = sc.nextLine();
                    System.out.print("Enter the new Model: ");
                    Model = sc.nextLine();
                    System.out.print("Enter the new Price: ");
                    price = sc.nextDouble();
                    System.out.print("Enter the new count: ");
                    count = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter the new Chipset: ");
                    Chipset = sc.nextLine();
                    for (Phone phone : PhoneList) {
                    phone.setBrand(brand);
                    phone.setModel(Model);
                    phone.setPrice(price);;
                    phone.setCount(count);
                    phone.setChipset(Chipset);

                    }
                } else{break;}

                System.out.print("Enter 1 to add more items, 2 to return to the product list: ");
                int exit = sc.nextInt();
                sc.nextLine();
                
                if (exit == 2) {
                    break;
                }
                
                
             }

             try {
                outfile = new PrintWriter(new File("Phone.txt"));
                for (Phone phone : PhoneList) {
                    outfile.print(phone.getBrand() + "|");
                    outfile.print(phone.getModel() + "|");
                    outfile.print(phone.getChipset() + "|");
                    outfile.print(phone.getPrice() + "|");
                    outfile.print(phone.getCount());
                    outfile.println();
                }
                outfile.close();
            } catch (FileNotFoundException ex) {
                System.out.println("File Phone.txt is not found");
            }

            break;

            case 3:

            i= -2;
            break;
        }

    }

    }


}
