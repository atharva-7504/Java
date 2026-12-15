public class Driver {

    static int minAgeofDriving = 18;    //static variable
    String name;
    int age;    //Instance variable
    String dateOfLicense;

    public boolean isAllowedtoDrive(){
        return this.age >= minAgeofDriving;
    }

    static void main(String[] args) {
//        Car myCar = new Car();
//        myCar.color = "Red";
//        myCar.currentFuelInLiters = 2;
//        myCar.drive();
//        myCar.drive();
//        System.out.println(myCar.currentFuelInLiters);

        Car swift = new Car("Pinnk");
        swift.addFuel(6);
        Car startedCar = swift.start();
        startedCar.drive();
        System.out.println(swift.color);
//        Driver d1 = new Driver();
//        d1.dateOfLicense = "6/10/2023";
//
//        Driver.minAgeofDriving  = 30;
//        System.out.println(minAgeofDriving);
//        System.out.println(d1.isAllowedtoDrive());

    }

}
