import java.util.*;
public class arraySearching {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = {3,4,5,6,1,2,9,7};
        System.out.println("----Welcome to array searching ----");
        System.out.println("Enter the number you want to search : ");
        int num = input.nextInt();
        boolean isFound = isFound(arr,num);
        if(isFound){
            System.out.println("Your number was found in array.");
        }else{
            System.out.println("Your number was not found in array.");
        }
    }

    public static boolean isFound(int[] arr,int num){
        int i = 0;
        while (i < arr.length){
            if(num == arr[i]){
                return true;
            }
            i++;
        }
        return false;
    }
}
