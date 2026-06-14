
public class Inventory {
    
    //Data Inventory
    protected  String Brand;
    protected  String Model;
    protected  double price;
    protected  int count;
    protected boolean available;
    //Class Constructor
    public Inventory (String Brand, String Modal, double price, int count) {
        
        this.Brand = Brand;
        this.Model = Modal;
        this.price = price;
        this.count = count;
    }

    public boolean availability(){
        if (this.count > 0){
            return available = true;
        }
        else{
            return false;
        }
    }   

    public String getBrand(){return Brand;}
    public String getModel(){return Model;}
    public double getPrice(){return price;}
    public int getCount(){return count;}

    public void setBrand(String Brand){ this.Brand=Brand;}
    public void setModel(String Modal){ this.Model=Modal;}
    public void setPrice(double Price){ this.price=Price;}
    public void setCount(int Count){ this.count=Count;}
}

