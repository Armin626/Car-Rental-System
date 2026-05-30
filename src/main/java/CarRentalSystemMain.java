import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CarRentalSystemMain {

    public static Scanner sc = new Scanner(System.in);

    Customer customer = new Customer();
    Car car = new Car();
    Rental rental = new Rental();

    List<Car> carList = new ArrayList<>();
    List<Customer> customerList = new ArrayList<>();
    List<Rental> rentalList = new ArrayList<>();

    void addCar(Car car){
        carList.add(car);
    }

    void addCustomer(Customer customer){
        customerList.add(customer);
    }

    public void rentCar(Car car, Customer customer, int rentDays){
        if (car.isAvailable()){
            car.rented();
            rentalList.add(new Rental(car, customer, rentDays));
        } else
            System.out.println("Car is not available. Choose another car");
    }

    public void returned(Car car){
        Rental removeCar = null;
        for (Rental rental1 : rentalList){  //finds the car int the list that the customer wants to return.
            if(rental.getCar() == car){ //if it finds the car it will then remove that car from rental and put isAvailabe == true
                removeCar = rental;
                break;
            }
        }

        if (removeCar != null){
            rentalList.remove(removeCar);
            System.out.println("Car returned successfully");
        } else
            System.out.println("Car was not rented");
    }

    public void menu(){
        while(true){
            System.out.println("-------Car Rental System--------");
            System.out.println("\n1. Rent a Car");
            System.out.println("2. Return a Car");
            System.out.println("3. Exit");

            System.out.println("Enter your Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 :
                    System.out.print("Please Enter your name : ");
                    String customerName = sc.nextLine();

                    System.out.println("Enter your age : ");
                    int age = sc.nextInt();

                    System.out.println("Enter your contact no. : ");
                    long contactNo = sc.nextLong();

                    if (age < 18 ){
                        System.out.println("Sorry You're underage, Hum gaadi denge to hume jail ho jaaegi!!");
                        break;
                    }

                    System.out.println("Available cars :- ");
                    for(Car car : carList){
                        System.out.println(car.getId() + " - " + car.getBrand() + " - " + car.getModel() + " - " + car.getBasePrice() + "/-");
                    }

                    System.out.print("Enter the ID of your choosen car : ");
                    String carId = sc.next();

                    System.out.print("Enter the no. of days you want to rent : ");
                    int rentDays = sc.nextInt();

                    sc.nextLine();

                    Customer newCustomer = new Customer((customerList.size() + 1), customerName, age, contactNo);
                    addCustomer(newCustomer);

                    Car selectedCar = null;
                    for(Car car : carList){
                        if(car.getId().equals(carId) && car.isAvailable() ){
                            selectedCar = car;
                            break;
                        }
                    }

                    if(selectedCar != null){
                        double totalPrice = selectedCar.calculatePrice(rentDays);
                        System.out.println("----------- Rental information ----------");
                        System.out.println("\nCustomer Id : " + newCustomer.getCustomerId());
                        System.out.println("Customer Name : " + newCustomer.getCustomerName());
                        System.out.println("Contact no. : " + newCustomer.getContactNo());
                        System.out.println("Selected car : " + selectedCar.getBrand() + " " + selectedCar.getModel());
                        System.out.println("Total rent days : " + rentDays);
                        System.out.println("Total Price for " + rentDays + " Days : " + totalPrice);

                        System.out.print("\nConfirm rent ? (Y/N) : ");
                        String confirm = sc.nextLine();

                        if(confirm.equalsIgnoreCase( "Y")){
                            rentCar(selectedCar, newCustomer, rentDays);
                            System.out.println("\nCar rented Successfully.");
                        } else
                            System.out.println("\nRental cancelled.");
                    } else {
                        System.out.println("Invalid Car selection or car is not available!");
                    }

                    break;

                case 2 :
                    System.out.println("Enter the Car Id you want to return : ");
                    carId = sc.nextLine();

                    Car carToReturn = null;
                    for(Car car : carList){
                        if(car.getId().equals(carId) && !car.isAvailable()){
                            carToReturn = car;
                            break;
                        }
                    }

                    if(carToReturn != null){
                        returned(carToReturn);
                        System.out.println("Car return Succefully by " + customer.getCustomerName());
                    } else {
                        System.out.println("Car was not rented or rental info is missing");
                    }

                    break;

                case 3:
                    System.exit(0);

                default:
                    System.out.println("Enter correct choice.");
            }
        }
    }

    public static void main(String[] args) {

    CarRentalSystemMain crs = new CarRentalSystemMain();

    Car car1 = new Car("A1", "City", "Honda", 1500, true);
    Car car2 = new Car("A2", "Civic", "Honda", 1800, true);
    Car car3 = new Car("A3", "Thar", "Mahindra", 2000, true);

    crs.addCar(car1);
    crs.addCar(car2);
    crs.addCar(car3);

    crs.menu();
    }
}
