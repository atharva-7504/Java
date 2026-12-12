public class simpleMethods {
    static void main(String[] args) {
        printFirstPattern();
    }
    public static void printFirstPattern(){
        int row = 0;
        while(row < 5){
            int col = 0;
            while(col < row) {
                System.out.print(" * ");
                col++;
            }
            row++;
            System.out.println();
        }

    }
}
