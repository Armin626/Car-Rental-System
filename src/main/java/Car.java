public class Car {

    private String id;
    private String model;
    private String brand;
    private double basePrice;
    private boolean isAvailable;

    Car(){
        super();
    }

    Car(String id, String model, String brand, double basePrice, boolean isAvailable){
        this.id = id;
        this.model = model;
        this.brand = brand;
        this.basePrice = basePrice;
        this.isAvailable = true;
    }

    public String getId(){return id;}
    public void setId(String id){this.id = id;}

    public String getModel(){return model;}
    public void setModel(String model){this.model = model;}

    public String getBrand(){return  brand;}
    public void setBrand(String brand){this.brand = brand;}

    public double getBasePrice(){return basePrice;}
    public void setBasePrice(int basePrice){this.basePrice = basePrice;}

    public boolean isAvailable(){return isAvailable;}
    public void setIsAvailable(boolean isAvailable){this.isAvailable = true;}

    public void rented(){isAvailable = false;}

    public void returned(){isAvailable = true;}

    public double calculatePrice(int rentalDays){return basePrice * rentalDays;}


    public String toString(){
        return "\n---------- Car Specifications --------- " +
                "Car Id :- " + id +
                "Car Model :- " + model +
                "Car Brand :- " + brand +
                "Car base Price :- " + basePrice +
                "Availability :- " + isAvailable;
    }
}
