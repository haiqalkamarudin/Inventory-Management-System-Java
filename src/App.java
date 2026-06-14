// import java.util.Scanner;

public class App extends Display{
    public static void main(String[] args) throws Exception {

        AddInventory dizznut = new AddInventory();
        dizznut.AddProduct();
        dizznut.UpdateInventory();
        dizznut.DisplayInventory();

        UserInterface usrCli = new UserInterface();
        usrCli.usrInterface();



    }
}