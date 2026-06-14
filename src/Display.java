import java.util.*;
import java.io.*;

public abstract class Display  {

    public void UpdateInventory(){

    PrintWriter outfile;
    Scanner infileLaptop,infilePhone;
    String line=null;
    

    try {
            
        infileLaptop = new Scanner(new File("Laptop.txt")).useDelimiter("|");
        infilePhone = new Scanner(new File("Phone.txt")).useDelimiter("|");
        outfile = new PrintWriter (new File("Inventory.txt"));
        
        outfile.println("=============================");
        outfile.println("|        Laptop List         |");
        outfile.println("=============================\n\n"); 

        while (infileLaptop.hasNextLine()) {             
            line = infileLaptop.nextLine();
            parseLaptop(line, outfile);   //call a method named parseLine() to tokenize a line of record
        } 
        infileLaptop.close();


        outfile.println("=============================");
        outfile.println("|        Phone List         |");
        outfile.println("=============================\n\n"); 

        while (infilePhone.hasNextLine()) {             
            line = infilePhone.nextLine();
            parsePhone(line, outfile);   //call a method named parseLine() to tokenize a line of record
        } 
      
        infilePhone.close();
        outfile.close();
    } //end try{}

    catch(FileNotFoundException ex){
      System.out.println("One or both files are not found");
    } //end catch{}

}

public void parseLaptop (String str, PrintWriter outfile){ 
    String brand, model, processor, gpu;
    double price;
    int count;

    Scanner sc = new Scanner(str);
    sc.useDelimiter("[|]");
    
    while (sc.hasNext()) {           
        brand = sc.next();
        model = sc.next();
        processor = sc.next();
        gpu = sc.next();
        price = sc.nextDouble();
        count =sc.nextInt();


        outfile.println("Brand: " + brand);
        outfile.println("Model: " + model);
        outfile.println("Processor: " + processor);
        outfile.println("Gpu: " + gpu);
        outfile.println("Price: " + price);
        outfile.println("Count: " + count);
        outfile.println();
    }

} //end of parseLine()



public void parsePhone (String str, PrintWriter outfile){ 
    String brand, model,chipset;
    double price;
    int count;

    Scanner sc = new Scanner(str);
    sc.useDelimiter("[|]");
    
    while (sc.hasNext()) {           
        brand = sc.next();
        model = sc.next();
        chipset = sc.next();
        price = sc.nextDouble();
        count =sc.nextInt();


        outfile.println("Brand: " + brand);
        outfile.println("Model: " + model);
        outfile.println("Chipset: " + chipset);
        outfile.println("Price: " + price);
        outfile.println("Count: " + count);
        outfile.println();
    }

} //end of parseLine()

public void DisplayInventory(){

    FileReader input = null;
    try {
      // Create an input stream
      input = new FileReader("Inventory.txt");

      int code;
      // Repeatedly read a character and display it on the console
      while ((code = input.read()) != -1)
        System.out.print((char)code);
    }
    catch (FileNotFoundException ex) {
      System.out.println("File temp.txt does not exist");
    }
    catch (IOException ex) {
      ex.printStackTrace();
    }
    finally {
      try {
        input.close(); // Close the stream
      }
      catch (IOException ex) {
        ex.printStackTrace();
      }
    }

}


}
