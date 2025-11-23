package loop;

public class For2 {

    public static void main(String[] args) {
        int sum =4;
        int endNum = 8;

        for (int i= 1; i <= endNum; i++) {
            sum =sum + i;
            System.out.println("i=" + i  + " sum=" + sum);
        }
    }
}
// 몇회 반복할거야 = while도 되긴 하지만 for이 구조적으로 더 깔끔하다