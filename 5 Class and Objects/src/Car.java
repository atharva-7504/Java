public class Car {

    static int noOfCarsSold;
    // Instance Variables
    int noOfWheels;
    String color;
    float maxSpeed;
    float currentFuelInLiters;
    int noOfSeats;

    //It executes only once when the class is first loaded into memory by the JVM
    static {
        noOfCarsSold = 0;
        System.out.println("Inside Static block");
    }
    // This will run for every instance created
    {
        noOfCarsSold++;
        System.out.println("Inside the Initialization block");
    }
    //Constructor
    Car(String color){
        noOfWheels = 4;
        this.color = color;
        maxSpeed = 120;
        currentFuelInLiters = 3;
        noOfSeats = 5;
    }
    Car(){
        this("black");
        currentFuelInLiters = 5;
    }


    //Instance Methods
    public Car start(){
        if(currentFuelInLiters == 0){
            System.out.println("Car is out of fuel!, can not start");
        } else if (currentFuelInLiters <= 5) {
            System.out.println("Car is in reserved mode,please Refuel.");
        }else {
            System.out.println("Car is started.");

        }
        return this;
    }


    public void drive(){
            System.out.println("Car is Driving.");
            currentFuelInLiters--;
    }
    public void addFuel(float currentFuelInLitersfuel){
        this.currentFuelInLiters += currentFuelInLitersfuel;
    }

    public float getCurrentFuelInLiters() {
        return currentFuelInLiters;
    }
}
