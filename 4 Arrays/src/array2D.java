import java.util.Arrays;

public class array2D {
    static void main(String[] args) {

        int[][] num = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(Arrays.deepToString(num));
        System.out.println(num.length);

        //Traversal
        int[][] arr = new int[3][3];
        int i = 0;
        while(i < arr.length){
            int j = 0;
            while(j < arr[i].length){
                arr[i][j] = (int) (Math.random()*100) ;
                System.out.print(arr[i][j] + " | ");
                j++;
            }
            i++;
            System.out.println();
        }

    }
}
