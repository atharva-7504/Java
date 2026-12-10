class typeCasting {
    static void main(String[] args) {

        // Explicit Type Casting (Data Loss)
        double num1 = 99.992929929d;
        int num2 = (int) num1;
        System.out.println(num2);

        // Implicit Type Casting  (Auto-Conversion)
        float num3 = 3.14155858f;
        double num4 = num3;
        System.out.println(num4);

        byte b1 = 10;
        byte b2 = 20;
        //byte sum = b1 + b2;   --> Compile Time Error (Arithimatic operation performed only on int,storing int into byte)
        int sum = (int) b1+b2;
        System.out.println(sum);


    }
}
