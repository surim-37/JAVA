package cond.ex;

public class GradeEx2 {

    public static void main(String[] args) {
        String grade = "B";

        String gra = switch (grade) {
            case "A" -> "좋은 성적입니다";
            case "B" -> "준수한 성적입니다";
            case "C" -> "그냥 성적입니다";
            default -> "잘못된 성적입니다";
        };
        System.out.println(gra);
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