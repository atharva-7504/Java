public class Static {
    static String university = "SPPU";
    int rollNo;
    String name;

    public void displayStudent() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", University: " + university);
    }
    public static void updateUniversity(String newUniversity) {
        university = newUniversity; // Can modify static variables
        System.out.println();
        // System.out.println(name); // Error! Cannot access non-static instance variable here.
    }
    static void main(String[] args) {
        // Calling static method directly using the class name (without creating an object)
        Static.updateUniversity("Savitribai Phule Pune University");
        System.out.println(university);

        //To use non static method and variable we need to create obj
        Static s1 = new Static();
        s1.displayStudent();

    }
}
