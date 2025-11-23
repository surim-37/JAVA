package scanner;

import java.util.Scanner;

public class ScannerWhile3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int sum = 0;

        while (true) {
            System.out.println("정수를 입력하세요 (0을 입력하면 종료): ");
            int a = input.nextInt();

            if (a == 0) {
                break;
            }
            sum += a;
        }
        System.out.println("입력한 모든 정수의 합: " + sum);
    }
}
