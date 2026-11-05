public class Laptop implements Device{
    private String brand;
    private String model;
    private String processorType;
    
    public Laptop(String brand, String model, String processorType){
        this.brand = brand;
        this.model = model;
        this.processorType = processorType;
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

    public void setProcessorType(String processorType){
        this.processorType = processorType;
    }

    public String getProcessorType(){
        return processorType;
    }

    @Override
    public void turnOn(){
        System.out.println("The " + brand + " " + model + " laptop is powering on.");
        System.out.println("Processor: " + processorType);
    }
}
