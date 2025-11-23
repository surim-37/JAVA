package array;

public class EnhancedFor1 {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        //일반 for문
        /*for(int i = 0; i < numbers.length; i++){
            int number = numbers[i];
            System.out.println(number);*/

        //향상된 for 문, for-each문 // 배열의 인덱스를 사용하지 않고, 종료조건을 주지 않아도 된다.
        for (int number : numbers) {
            System.out.println(number);
        }
    }
}
        //for- each문을 사용할 수 없는 경우, 증가하는 index 값 필요할 때 사용x
        //for(int i = 0; i < numbers.length; i++) {
        //System.out.println("number" + i + "번의 결과는: " + number[i]);

        // iter = for (int number : numbers) {

