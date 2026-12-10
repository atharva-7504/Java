import java.util.Scanner;
class userInput {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter bloood group : ");
        char g = input.next().charAt(2);
        System.out.println(g);
        System.out.print("Please Enter you Name : ");
        String name = input.nextLine();         //  .nextLine() --> It takes whole line as input with spaces
        System.out.println(name);
        System.out.print("Please Enter you Name : ");
        String Fname = input.next();            //  .next() --> It removes spaces and takes single word(token)
        System.out.println(Fname);

        System.out.print("Enter your grade: ");
        char grade = input.next().charAt(5);    // .next().chartAt(position) --> It takes input after previous input based on position
        System.out.println(grade);
        input.close();
    }
}
