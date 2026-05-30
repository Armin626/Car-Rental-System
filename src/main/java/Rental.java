public class Rental {

    private Car car;

    private Customer customer;

    private int rentDays;

    public Rental(){};

    public Rental(Car car, Customer customer, int rentDays){
        this.car = car;
        this.customer = customer;
        this.rentDays = rentDays;

    }

    public Car getCar(){return car;}
    public void setCar(Car car){this.car = car;}

    public Customer getcustomer(){return customer;}
    public void setCustomer(Customer customer){this.customer = customer;}

    public int getRentDays(){return rentDays;}
    public void setRentDays(int rentDays){this.rentDays = rentDays;}

    public String toString(){
        return "Car :- " + car +
                "Customer :- " + customer +
                "Rent Days :- " + rentDays ;
    }

}
