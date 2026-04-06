class dataType {
    public static void main(String[] args) {
        // Primitive data types in Java
        byte byteValue = 10;
        short shortValue = 32000;
        int intValue = 200_000_000;
        long longValue = 9_000_000_000L;
        float floatValue = 3.14f;
        double doubleValue = 3.14159265359;
        char charValue = 'A';
        boolean booleanValue = true;
        byte k = (byte) intValue;
        System.out.println(k);
        System.out.println("Primitive Data Types in Java:");
        System.out.println("byte    = " + byteValue);
        System.out.println("short   = " + shortValue);
        System.out.println("int     = " + intValue);
        System.out.println("long    = " + longValue);
        System.out.println("float   = " + floatValue);
        System.out.println("double  = " + doubleValue);
        System.out.println("char    = " + charValue);
        System.out.println("boolean = " + booleanValue);

        System.out.println();
        System.out.println("Java Literals:");
        int decimalLiteral = 10;
        int binaryLiteral = 0b1010;
        int octalLiteral = 012;
        int hexLiteral = 0xA;
        double scientificLiteral = 1.23e3;
        char escapeLiteral = '\n';
        String stringLiteral = "Hello Java";
        boolean trueLiteral = true;
        String nullLiteral = null;

        System.out.println("decimal literal      = 10      -> " + decimalLiteral);
        System.out.println("binary literal       = 0b1010  -> " + binaryLiteral);
        System.out.println("octal literal        = 012     -> " + octalLiteral);
        System.out.println("hexadecimal literal  = 0xA     -> " + hexLiteral);
        System.out.println("scientific literal   = 1.23e3  -> " + scientificLiteral);
        System.out.println("char escape literal  = '\\n'    -> this prints a new line:");
        System.out.println("First Line" + escapeLiteral + "Second Line");
        System.out.println("string literal       = \"Hello Java\" -> " + stringLiteral);
        System.out.println("boolean literal      = true    -> " + trueLiteral);
        System.out.println("null literal         = null    -> " + nullLiteral);

        // Non-primitive (reference) data types
        int[] numbers = { 10, 20, 30, 40 };
        Object objectValue = "Any object can be stored here";

        System.out.println();
        System.out.println("Non-Primitive Data Types in Java:");
        System.out.println("String = " + stringLiteral);
        System.out.print("Array   = ");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
        System.out.println("Object  = " + objectValue);
    }
}
