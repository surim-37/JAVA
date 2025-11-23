package loop;

public class NestedEx1 {

    public static void main(String[] args) {

        for(int i = 1; i <= 9; i++) {
            for( int j = 1; j <= 9; j++) {
                System.out.println(i + " * " + j + " = " + (i*j));
            }
        }
    }
}


    /* public static void main(String[] args) {

        for(int i= 1; i <= 9; i++ ) {
            int sum = i * i;
            System.out.println(i + " * " + i + " = " + sum);
        }
    }
}
내가 짠건데 그냥 같은걸로 곱하기만 했다. 문제는 1단~ 9단인것*/