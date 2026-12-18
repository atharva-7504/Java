class Calc{     //final Calc{ ....}
    public void show(){
        System.out.println("in Calc show");
    }
    public void add(int a ,int b){
        System.out.println(a+b);
    }
}
class AdvCalc extends Calc{
    public void show(){
        System.out.println("in Adv show");
    }
}
public class finalKeyword {
    static void main(String[] args) {
        //final-variable
        final double pie = 3.141580;
        System.out.println(pie);
        AdvCalc c = new AdvCalc();
        c.show();
       
    }
}
