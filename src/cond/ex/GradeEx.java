package cond.ex;

public class GradeEx {

    public static void main(String[] args) {
        String grade = "B";

        switch (grade) {
            case "A" :
                System.out.println("탁월한 성과입니다!");
                break;
            case "B" :
                System.out.println("좋은 성과입니다!");
                break;
            case "C" :
                System.out.println("준수한 성과입니다!");
                break;
            case "D" :
                System.out.println("향상이 필요한 성과입니다!");
                break;
            case "F" :
                System.out.println("불합격입니다!");
                break;
            default:
                System.out.println("잘못된 학점입니다");
        }
    }
}

/*public class Switch4 {

    public static void main(String[] args) {
        int grade = 2;

        int coupon = switch (grade) {
            case 1 -> 1000;
            case 2 -> 2000;
            case 3 -> 3000;
            default -> 500;
        }; // 닫아야 한다
        System.out.println("발급받은 쿠폰 " + coupon);
    }
}*/