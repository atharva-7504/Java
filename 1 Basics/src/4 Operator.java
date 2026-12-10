class Operator {
    static void main(String[] args) {
        //Assignment Operator
        int myInt = 9;
        System.out.println(myInt);
        int newInt = myInt;
        System.out.println(newInt);

        // Arithmetic operator
        int a = 5;
        int b = 2;

        System.out.println(a/b);
        System.out.println((double)a/b);

        System.out.println(-5 % 2);  //  the remainder always takes the sign of the dividend (the number on the left side of the % operator).
        System.out.println(0 % 2);
        System.out.println(2 % 5);  // whenever the left-hand operand is smaller than the right-hand operand, the result of left % right will always simply be the left-hand operand itself.
        System.out.println(10.78 % 2);

        // Shorthand Operator
        a += b;
        System.out.println(a);
        a *= b;
        System.out.println(a);
        b -= a;
        System.out.println(b);

        byte b1 = 10;
        //b1 = b1 + 5 // Error! (b + 5 promotes to int, cannot assign int back to byte)
        b1 += 5; // Under the hood, Java automatically casts it: b = (byte)(b + 5);
        System.out.println(b1);

        // Unary Operator
        int x,y,z;
        x = 2;y=4;
        z = -x;
        System.out.println(z);
        x = -z;
        System.out.println(x);

        System.out.println(x++);
        System.out.println(++x);

        System.out.println(--y);
        System.out.println(y--);

        // Relational operator
        // Every relational operator always evaluates and returns a boolean value: either true or false
        int a1 = 5;
        int b2 = 5;
        System.out.println(a1 == b2);

        String s1 = new String("Hello");
        String s2 = new String("Hello");
        System.out.println(s1 == s2); // (Different memory locations)
        System.out.println(s1.equals(s2)); // true (Content comparison)

        //Ternary Operator
        int n1 = 10;
        int n2= 101;
        if(n1>n2){
            System.out.println(" greatest : " + n1);
        }else{
            System.out.println(" greatest : " + n2);
        }

        int greaterNo = (n1 > n2) ? n1 : n2;

        System.out.println(greaterNo);



    }
}
