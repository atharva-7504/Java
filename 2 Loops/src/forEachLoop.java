public class forEachLoop {
    static void main(String[] args) {
        String[] names = new String[] {"Atharva","Shyam","Ram","Ganesh","Mohit"};
        int[][] numArr = new int[][] {{1,2,3,4,5,6},{5,6,3,4,5},{1,2,3}};
        printArr(names);
        printArrforEach(names);
        printArrforEachNo(numArr);
    }
    public static void printArr(String[] names){
        for(int i = 0;i<names.length;i++){
            System.out.println(names[i]);
        }
    }
    public static void printArrforEach(String[] names){
        for(String name: names){
            System.out.print(name + " , ");
        }
    }

    public static void printArrforEachNo(int[][] numArr){
        for(int[] num: numArr){
            for (int num1:num){
                System.out.println();
                System.out.println(num +  " , ");
            }
            }
    }
}
