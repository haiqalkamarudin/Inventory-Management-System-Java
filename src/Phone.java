public class Phone extends Inventory implements Spec{
    String Chipset;

    public Phone(String Brand,String Model,double price,int count,String Chipset){
        super(Brand, Model, price,count);
        this.Chipset= Chipset;
    }

    public String getChipset(){return Chipset;}
    public void setChipset(String chipset){this.Chipset=chipset;}

    public void HighSpec(){
        System.out.println("This phone is a smartphone.");
    }
    public void LowSpec(){
        System.out.println("This phone is only for calls and text.");
    }
}
