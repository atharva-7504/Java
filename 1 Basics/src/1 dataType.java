class dataType {

    /**
    1) Java uses Unicode (specifically UTF-16), not just ASCII.
    2) That is why a char in Java takes 2 bytes (16 bits) with a range of 0 to 65535 ('\u0000' to '\uffff'),
    allowing it to represent characters from languages worldwide (Hindi, Japanese, symbols, etc.), unlike C/C++ where char is typically 1 byte for ASCII.
    3) Java is both statically and strongly typed language.
        ~ Statically typed is about when types are checked (at compile time).
        ~ Strongly typed is about how strictly types are enforced (preventing unsafe mixing or automatic conversion between incompatible types).
        ~ Weakly Typed - JavaScript allow things like 10 - "5" by silently converting "5" into a number 
    */
     // default values are set to instance variables
    int b;       
    char ch;
    static void main(String[] args) {
        // local variables must be initailized value before accessing
        byte a = -128;
        System.out.println(a);
        int myNumber; //variable declaration
        myNumber = 1_00_000;  //variable initialization
        System.out.println(myNumber);
        System.out.println(Integer.MAX_VALUE);
        float myFloat = 5.83__62522525f;  //6 digit after decimal
        System.out.println(myFloat);
        double myDouble = 5.8226263546575757575d;    //15 digit after decimal
        System.out.println(myDouble);
        long l = 10000000000000000L;
        System.out.println(l);
        char char1 = 5767;
        char char2 = 'N';
        System.out.println(char1);
        String wishes = "Excited to Learn Java!";
        System.out.println(wishes);

        // If you write var b;, there is no value for the compiler to look at, so it cannot deduce whether b is an int, String, or something else.
        var count = 0;
        System.out.println(count);
    }
}
