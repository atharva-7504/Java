public class Patterns{
    public static void main(String[] args) {

        for(int i = 1; i<=5; i++){
            System.err.println("* * * * *");
        }

        System.out.println();

        //Print reverse of a number
        int num = 6788970;
        while(num>0){
            int LastDigit = num % 10;
            System.out.print(LastDigit);
            num = num/10;
        }
        while(num>0){
            int rev = 0;
            int LastDigit = num %10;
            rev = (rev * 10) + LastDigit;
            System.out.print(rev);
            num = num / 10;
        }

        System.out.println();

        for (int m=1; m<= 5; m++){
            for (int n=1; n<=m; n++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();

        for (int m=1; m<= 5; m++){
            for (int n=5; n>=m; n--){
                System.out.print("*");
            }
            System.out.println();
        }

        for (int m=1; m<= 5; m++){
            for (int n=1; n<=m; n++){
                System.out.print(n);
            }
            System.out.println();
        }

        System.out.println();

        char a = 'a';
        for (int m= 1; m<= 4; m++){
            for (int n=1; n<=m; n++){
                System.out.print(a++);
            }
            System.out.println();
        }
       
    }
}