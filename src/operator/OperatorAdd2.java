package operator;

public class OperatorAdd2  {

    public static void main(String[] args) {
        int a = 1;
        int b = 0;

        b=++a; // a = a + 1 // b = a
        System.out.println("a = " + a + ", b = " + b);
        //전위 증감연산자

        a = 1;
        b = 0;

        b = a++; // b = a // a = a + 1
        System.out.println("a = " + a + ", b = " + b);
        //후위 증감 연산자

        ++a;
        a++;
        System.out.println("a = " + a);
        //단독으로 있을 때는 같다
    }
}
