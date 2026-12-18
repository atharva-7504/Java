public class mutableStrings {
    static void main(String[] args) {

        //StringBuffer
        StringBuffer str1 = new StringBuffer("");
        System.out.println(str1.capacity()); //default : 16
        str1.append("This is string made using StringBuffer");
        System.out.println(str1.capacity());    // after appending capacity : str1.capacity() + 16
        System.out.println(str1);

        //StringBuilder
        StringBuilder str2 = new StringBuilder("This is string made using StringBuilder");
        System.out.println(str2);

        //String
        String str3 = str1.toString();
        System.out.println(str3);

        String str4 = new String("This is string made using String Class");
        System.out.println(str4);
    }
}
