class Computer{
    public void playMusic(){
        System.out.println("Music Playing ....");
    }
    public String getmeAPen(int a){
        if(a>=10){
            System.out.println("It is expensive one.");
            return "Pen";
        }
        return "Nothing";
    }
}

public class Functions {

    //Function for finding average of no's
    public static void avg(int a,int b ,int c){
        int avg = (a + b + c)/3;
        System.out.println(avg);
    }
    
    //Function for finding product of 2 no's
    public static int product (int a,int b){
        return a*b;
    }
    
    // Factorial
    public static int factorial (int num){
        int fact = 1;
        for (int i=1;i <=num;i++){
            fact *= i;
        }
        return fact;
    }

    //Binomail Coefficient
    public static int binomialCoefficient(int num, int r){
        int n_factorial = factorial(num);
        int r_factorial = factorial(r);
        int nmr_factorial = factorial(num - r);
        int binCoeff = n_factorial/(r_factorial*nmr_factorial);
        return binCoeff;
    }

    //Function Overloading using Parameters
    public static int sum(int num1, int num2){
        return num1 + num2;
    }
    public static int sum (int num1, int num2, int num3){
        return num1 + num2 + num3;
    }

    //Function Overloading using  datatypes
    public static float sum(float num1 , float num2){
        return num1 + num2;
    }

    public static void main(String[] args) {
        avg(2,3,4);
        int result = product(3, 5);
        System.out.println(result);
        int fact = factorial(3);
        System.out.println(fact);
        int binomialCoefficient = binomialCoefficient(5, 2);
        System.out.println(binomialCoefficient);
        System.out.println(sum(6,7,8));
        System.out.println(sum(6,8));
        System.out.println(sum(5.77f,6.777f));
        Computer obj = new Computer();
        obj.playMusic();
        String str = obj.getmeAPen(40);
        System.out.println(str);
    }
}
