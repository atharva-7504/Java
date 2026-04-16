class Calculator{
    int add(int n1, int n2){
        return n1 + n2;
    }
    int add(int n1, int n2, int n3){
        return n1+n2+n3;
    }
}

public class Methods {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        int result = obj.add(1,2);
        System.out.println("Addition : " + result);
        System.out.println(obj.add(1, 5,7));
    }
}
