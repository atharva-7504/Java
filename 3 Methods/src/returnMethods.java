import java.util.*;
public class returnMethods {
    static void main(String[] args) {
        greet();
        int num1 = readNumbers();
        int num2 = readNumbers();
        int sum = sum(num1,num2);
        System.out.println("Sum : " + sum);
    }
    public static int sum(int n1,int n2){
        return n1+n2;
    }
    public static int readNumbers(){
        Scanner input = new Scanner(System.in);
        System.out.println("Please Enter a number : ");
        int num = input.nextInt();
        return num;
    }
    public static void greet(){
        System.out.println(" ---- Welcome to the Calculator ! ---- ");
    }
}
