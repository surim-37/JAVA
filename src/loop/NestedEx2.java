package loop;

public class NestedEx2 {

    public static void main(String[] args) {
        int rows = 56;

        for(int i = 1; i<= rows; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
//print = 줄 안바꾸고 이어붙이기
