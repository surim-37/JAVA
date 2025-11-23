package operator;

public class Operator {
    public static void main(String[] args) {
        int a = 5;
        int b = 0;

        //덧셈
        int sum = a + b;
        System.out.println("a + b = " + sum);

        //뺄셈
        int diff = a - b;
        System.out.println("a - b = " + diff);

        // 곱셈
        int multi = a * b;
        System.out.println("a * b = " + multi);

        int div = a / b;
        System.out.println("a / b = " + div);
        //2.5가 나와야되는데 int형으로 나와서 소수점이 날라감. 형변환에서 다시. 정수만 표션가능

        int mod = a % b; // 5/2 의 나머지 1
        System.out.println("a % b = " +mod);
    }
    //0으로 나누게 되는 것은 수학에서 있을 수 없음 따라서 오류. 예외처리
}
