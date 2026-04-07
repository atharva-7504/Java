public class TypeCasting {
    public static void main(String[] args) {
        
        byte num1 = 124;
        int num2 = 45678;
        byte num3 ;
        num3 = (byte)num2;  // num2 % 256
        System.out.println(num3);

        float a = 6.9948f;
        int b = (int)a;     // Remaining values after decimal removed
        System.out.println(b);
    }
}
