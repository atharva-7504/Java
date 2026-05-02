public class Operators {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;

        System.out.println("Arithmetic Operators");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        System.out.println("\nUnary Operators");
        int x = 5;
        System.out.println("x = " + x);
        System.out.println("x++ = " + x++);
        System.out.println("after x++ = " + x);
        System.out.println("++x = " + ++x);
        System.out.println("after ++x = " + x);
        System.out.println("x-- = " + x--);
        System.out.println("after x-- = " + x);
        System.out.println("--x = " + --x);
        System.out.println("after --x = " + x);

        System.out.println("\nAssignment Operators");
        int y = 10;
        System.out.println("y = " + y);
        y += 5;
        System.out.println("y += 5 : " + y);
        y -= 2;
        System.out.println("y -= 2 : " + y);
        y *= 3;
        System.out.println("y *= 3 : " + y);
        y /= 2;
        System.out.println("y /= 2 : " + y);
        y %= 4;
        System.out.println("y %= 4 : " + y);

        System.out.println("\nRelational Operators");
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));

        System.out.println("\nLogical Operators");
        boolean p = true;
        boolean q = false;
        System.out.println("p && q : " + (p && q));
        System.out.println("p || q : " + (p || q));
        System.out.println("!p     : " + (!p));

        System.out.println("\nBitwise Operators");
        int m = 5;
        int n = 3;
        System.out.println("m & n : " + (m & n));
        System.out.println("m | n : " + (m | n));
        System.out.println("m ^ n : " + (m ^ n));
        System.out.println("~m    : " + (~m));

        System.out.println("\nShift Operators");
        int s = 8;
        System.out.println("s << 1  : " + (s << 1));
        System.out.println("s >> 1  : " + (s >> 1));
        System.out.println("s >>> 1 : " + (s >>> 1));

        System.out.println("\nTernary Operator");
        int max = (a > b) ? a : b;
        System.out.println("Max = " + max);
    }
}
