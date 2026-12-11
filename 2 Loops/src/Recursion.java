import java.util.Scanner;

public class Recursion {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("---- Factorial Generator ---- ");
        System.out.println("Please Enter your number : ");
        int num = input.nextInt();
        Recursion factIterative = new Recursion();
        Recursion factRecursive = new Recursion();
//      long fact = factIterative.factorialIterative(num);
        long fact = factRecursive.factorialRecursive(num);
        System.out.println("Factorial of your numbr is : " + fact);
    }
    public long factorialIterative(int n){
        long fact = 1;
        for(int i = 1; i <= n; i++){
            fact = fact * i;
        }
        return fact;
    }
    public long factorialRecursive (int n){
        if(n == 1){
            return 1;
        }
        return n * factorialRecursive(n-1);
    }
}
