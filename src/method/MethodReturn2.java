package method;

public class MethodReturn2 {

    public static void main(String[] args) {
        System.out.println(checkAge (90));
        checkAge(90);
        checkAge(50);
        checkAge(9);
    }

    public static int checkAge(int age) {
        if (age < 18) {
            System.out.println(age + "살, 미성년자는 출입이 불가능합니다.");
            return 10654654;
        }
        System.out.println(age + "살, 입장하세요");
        return 15;
    }
}
