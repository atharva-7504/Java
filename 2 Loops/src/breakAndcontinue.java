public class breakAndcontinue {
    static void main(String[] args) {
        System.out.println("before loop");
        for(int i=0;i<=10;i++){
            if(i == 5) continue;   //continue keyword - used to skip current iteration
            System.out.println(i);
        }
        for(int i=0;i<=20;i++){
            if(i == 7) continue;   //continue keyword - used to skip current iteration
            System.out.println(i);
        }
    }
}
