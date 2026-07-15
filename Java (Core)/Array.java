import java.util.*;
public class Array {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Creating array with initialization
        int num[] = {1,2,3,4,5};
        System.out.println(num);    //this gives the memory reference not the actual array values
        System.out.println(Arrays.toString(num));

        //Creating array by assigning size
        int arr[] = new int[5];
        //initialization
        for (int i=0; i<=4; i++){
            arr[i] = i;
            System.out.println(arr[i]);
        }   

        //Multidimensional array
        int arr1[][] = {{12,23,4},{23,22,3},{5,4,5,6}};
        System.out.println(Arrays.deepToString(arr1));
        
        int num1[][] = new int[3][4];
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
                num1[i][j] = (int) (Math.random()*100);
                System.out.print(num1[i][j] + " ");
            }
            System.out.println();
        }

        for(int n[] : num1){
            for(int m : n){
                System.out.print(m + " ");
            }
            System.out.println();
        }
        

        // Jagged Array
        int j[][] = new int [3][];
        j[0] = new int[5];
        j[1] = new int[2];
        j[2] = new int[3];

        for(int i=0; i<j.length; i++){
            for(int col=0; col < j[i].length; col++){
                j[i][col] = (int)(Math.random()*100);
                System.out.print(j[i][col] + " " );
            }
            System.out.println();
        }

        for(int n[] : j){
            for(int m : n){
                System.out.print(m + " ");
            }
            System.out.println();
        }

        // 3D array
        int nums[][][] = new int [3][4][5];
        for(int i=0; i< nums.length; i++){
            for(int col=0; col < nums[i].length; col++){
                for(int k=0; k<nums[i][col].length; k++){
                    nums[i][col][k] = (int)(Math.random()*100);
                    System.out.print(nums[i][col][k] + " " );
                }
                System.out.println();
            }
            
        }

        // Creation
        String names[] = new String[5];
        int numbers[] = {1,2,3,4,5,6};
        char symbol[] = {'a','b','c'};
        System.out.println(Arrays.toString(numbers));
        
        for(int i=0;i<names.length; i++){
            names[i] = input.next();
        }
        System.out.println(Arrays.toString(names));
        int n = 5;
        update(names,n);      // pass by reference
        System.out.println("Length of names[] is " + names.length);
        System.out.println(Arrays.toString(names));
        System.out.println("Value of n : " + n);

        input.close();
    }
    public static void update(String arr[],int n){
        for(int i=0; i< arr.length;i++){
            arr[i] = arr[i] + "❤️";
        }
        n = n + 5;
        System.out.println(Arrays.toString(arr));
        System.out.println("Updated value of n :" + n);
    }
}
