public class Smartphone implements Device{
    private String brand;
    private String model;
    private double screenSize;
    
    public Smartphone(String brand, String model, double screenSize){
        this.brand = brand;
        this.model = model;
        this.screenSize = screenSize;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }

    public String getBrand(){
        return brand;
    }

    public void setModel(String model){
        this.model = model;
    }

    public String getModel(){
        return model;
    }

    public void setScreenSize(double screenSize){
        this.screenSize = screenSize;
    }

    public double getScreenSize(){
        return screenSize;
    }

    @Override
    public void turnOn(){
        System.out.println("The " + brand + " " + model + " smartphone is powering on.");
        System.out.println("Screen Size: " + screenSize);
    }
}
