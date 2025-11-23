package method;

public class Overloading4 {

    public static void main(String[] args) {
        System.out.println("1: " + add(1, 2));
        System.out.println("2: " + add(2.9, 5.9));
    }


    public static double add(double a, double b) {
        System.out.println("2번 호출");
        return a + b;
    }
}
// 작은거에서 큰거는 자동 형변환이 되서 메서드 int없애도 똑같이 돌아간다
//if 맞는 타입의 매서드 있으면 글로 먼저가긴한다