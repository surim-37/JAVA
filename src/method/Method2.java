package method;

public class Method2 {

    public static void main(String[] args) {
        printHeader();
        printFooter();
    }
    public static void printHeader() {
        System.out.println("=프로그램을 시작합니다 =");
        return;
    }
    public static void printFooter() {
        System.out.println("=프로그램을 종료합니다=");
        //return; (반환값이 없을 때(void)는 자바가 알아서 넣어주기도 한다 생략가능)
    }
}
