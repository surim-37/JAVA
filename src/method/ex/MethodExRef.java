package method.ex;

public class MethodExRef {

    public static void main(String[] args) {

        System.out.println("평균값:" + average(1, 2, 3));
        System.out.println("평균값:" + average(25, 15, 35));
    }

    public static double average(int a, int b, int c) {
        int sum = a + b + c;
        return sum / 3.0; //3으로 하면 int로 소수점 날아갈 수 있다
    }
}