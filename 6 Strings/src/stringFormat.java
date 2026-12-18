public class stringFormat {
    static void main(String[] args) {
        String name ="Atharva";
        float marks = 82.80f;
        StringBuilder a = new StringBuilder("aaaaa");
        a.append("bbbb");
        System.out.println(a);
        System.out.println(a);
        System.out.println("Hello " + name + ", your marks are : " + 45);
        System.out.printf("Hello %S, your marks are : %.1f%% %n",name,marks);
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("stringFormat{");
        sb.append('}');
        return sb.toString();
    }
}
