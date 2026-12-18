public class ToString {
    int noOfWheels;
    int noOfSeats;
    String color;
    int maxSpeed;

    //Constructor


    public ToString(String color, int noOfWheels, int noOfSeats, int maxSpeed) {
        this.color = color;
        this.noOfWheels = noOfWheels;
        this.noOfSeats = noOfSeats;
        this.maxSpeed = maxSpeed;
    }

    //Overriding the toString() method
    @Override
    public String toString() {
        return "{ My car color : " +color + " \n No of Wheels : " + noOfWheels + " \n No of Seats : " + noOfSeats + " \n Max Speed Limit : " + maxSpeed + " } ";
    }

    static void main(String[] args) {
        ToString car = new ToString("Red",4,5,160);
        System.out.println(car);    //Every class in Java inherits the Object class (either directly or indirectly). Because of this, every object automatically has access to a default version of toString()
    }
}
