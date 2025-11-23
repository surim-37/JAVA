package array;

public class ArrayDi3 {
    public static void main(String[] args) {
        // 2x3 2차원 배열을 만든다
        int[][] arr = /*new int[2][3];생략가능*/ {
            {1,2,3},
            {4,5,6}
        };

        /*arr[0][0] = 1; //0행, 0열 출력
        arr[0][1] = 2;
        arr[0][2] = 3;
        arr[1][0] = 4;
        arr[1][1] = 5;
        arr[1][2] = 6;*/

        for (int row = 0; row < arr.length; row++) {
            for (int column = 0; column < arr[row].length; column++){
                System.out.print(arr[row][column]);
            }
            System.out.println();//한 행이 끝나면 라인을 변경한다
            /*System.out.print(arr[row][0] + " ");
            System.out.print(arr[row][1] + " ");
            System.out.print(arr[row][2] + " ");
            System.out.println();// 한 행 끝나면 라인 변경*/
        }
    }
}


        /*System.out.print(arr[1][0] + " ");
        System.out.print(arr[1][1] + " ");
        System.out.print(arr[1][2] + " ");
        System.out.println();*/

