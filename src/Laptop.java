public class Laptop extends Inventory implements Spec{

    String Processor;
    String GPU;

    public Laptop(String Brand,String Model,double price,int count,String Processor,String GPU) {
        super(Brand, Model, price,count);
        this.GPU=GPU;
        this.Processor=Processor;
    }
    
    public String getProcessor(){return Processor;}
    public String getGPU(){return GPU;}

    public void setProcessor(String processor){this.Processor=processor;}
    public void setGPU(String gpu){this.GPU=gpu;}

    public void HighSpec(){
        System.out.println("This Laptop is suitable for high performance gaming.");
    }

    public void LowSpec(){
        System.out.println("This Laptop is only suitable for office work. ");
    }

}
