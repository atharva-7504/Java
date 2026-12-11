import java.util.Scanner;
public class doWhileLoop {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int i = 0;
        int age = input.nextInt();
        do{
            System.out.println("Please Enter your age : ");
            age = input.nextInt();
        }while(age < 0 || age > 100);
        System.out.println("Your age is : " + age);

    }
}
