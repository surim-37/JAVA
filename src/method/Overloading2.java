package method;

public class Overloading2 {

    public static void main(String[] args) {
        System.out.println(myMethod(1,5.5));
        myMethod(1.5,6);

    }

    public static double myMethod(int a, double b) {
        System.out.println("int a, double b");
        return a + b;
    }

    public static void myMethod(double a, int b){
        System.out.println("double a, int b");
    }
}