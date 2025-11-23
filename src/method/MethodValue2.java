package method;

public class MethodValue2 {

    public static void main(String[] args) {
        int number = 5;
        System.out.println("1. changeNumber 호출 전, number: " + number);
        changeNumber(number);
        System.out.println("4. changeNumber 호출 전, number: " + number);
    }
    public static void changeNumber(int number){
        System.out.println("2. changeNumber 변경 전, number: " + number);
        number = number * 2;
        System.out.println("3. changeNumber 변경 전, number: " + number);
    }
}
//이름이 같아도 완전히 다른공간에서 생긴 다른 것 (다른 메모리 공간의 지역변수)
//문제가 많다,,,
//리턴을 안했네 다른값이네 void네