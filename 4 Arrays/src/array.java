import java.util.*;
public class array {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //declaration
        int[] myArr = new int[4];
        //initialization
        myArr[0] = 71;
        myArr[1] = 16;
        myArr[2] = 51;
        myArr[3] = 21;
        //accessing arr elements
        System.out.println(myArr[0]);


        int[] myInt = {81,91,91,1,2,3};
        int indx = 3;
        System.out.println(myInt[indx]);

        int i = 0;
        while(i < myInt.length){
            System.out.println(myInt[i]);
            i++;
        }

        System.out.println();
        System.out.println("Default Initialization Rules");

        String[] name = new String[4];
        System.out.println(name[3]);

        int[] num = new int[4];
        System.out.println(num[3]);

        boolean[] b = new boolean[4];
        System.out.println(b[2]);



    }
}
