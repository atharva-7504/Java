/** While
for Loop
do while
**/
import java.util.*;
public class Loop {

    // Optimized way to check whether no is prime or not
    public static boolean isPrime(int n){
        boolean isPrime = true;
        if(n == 2){
            return true;
        }
        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i == 0){
                 return false;
            }
        }return true;
    }

    // Range of prime no's
    public static void PrimesinRange(int n){
        boolean isPrime = true;
        if(n == 2){
            System.out.println(n);
        }
        for(int i = 2; i <= n; i++){
            if(isPrime(i)){
                System.out.print(i + " ,");
            }
        }
    }

    // Binary to Decimal conversion
    public static void binarytoDecimal(int n){
        int binaryNo = n;
        System.out.print("Binary " + binaryNo + " ---->  " );
        int decimal = 0;
        int pow = 0;
        while(binaryNo > 0){
            int lastdigit = binaryNo%10;
            decimal = decimal + (lastdigit * (int)Math.pow(2,pow));
            pow++;
            binaryNo = binaryNo/10;
        }
        System.out.print("decimal " + decimal);
    }
         
    // Decimal to Binary conversion
    public static void decimaltoBinary(int n) {
        int decimalno = n;
        System.out.print("Decimal " + decimalno + " ---->  ");
        int binary = 0;
        int pow = 0;
        while(decimalno > 0){
            int remainder = decimalno % 2;
            binary = binary + remainder * (int)Math.pow(10, pow);
            pow++;
            decimalno = decimalno/2;
        }
        System.out.println("Binary : " + binary);
    }
      

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        //     // Sum of n natural no's
        //     int n = input.nextInt();
        //     int j = 0;
        //     int sum = 0;
        //     while(j <= n){
                
        //         sum = sum +j;
                
        //         j++;
                
        //     }
        //     System.out.println(sum );


        //     // Printing Reverse of given number
        //     int num = 23456789;
        //     int rev = 0;
        //     while(num > 0){
        //         int lastDigit = num % 10;
        //         rev = (rev * 10) + lastDigit;
        //         num /= 10;
        //     }
        //    System.out.println(rev);

        //    // Use of break
        //     for(int i=0 ; i < 100; i++){
        //         System.out.println("Hello");
        //         if(i == 30){
        //             break;
        //         }
        //     }

        //     // Multiplication Table from (1-10)
        //     for (int i = 1; i <= 10; i++){
        //         for (int k = 1; k <= 10; k++){
        //             System.out.println(i + " X " + k + " = " + (i*k));
        //             if(k == 10){
        //             System.out.println(" ");
        //             continue;
        //             }
        //         }
        //     }

        //     // To check whether no is prime or not
        //     int n1 = 1;
        //     // System.out.print(isPrime(n1));
        //     PrimesinRange(10);

        
        binarytoDecimal(111);
        System.out.println();
        decimaltoBinary(524);
        input.close();
        }
}
