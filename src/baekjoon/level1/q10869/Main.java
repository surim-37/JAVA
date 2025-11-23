package baekjoon.level1.q10869;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int A = scanner.nextInt();
        int B = scanner.nextInt();

        int sum = A+B;
        System.out.println(sum);
        int mi = A-B;
        System.out.println(mi);
        int rhq = A*B;
        System.out.println(rhq);
        int sksn = A/B;
        System.out.println(sksn);
        int skaj = A%B;
        System.out.println(skaj);
    }
}

