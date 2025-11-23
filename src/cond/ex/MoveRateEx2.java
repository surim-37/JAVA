package cond.ex;

public class MoveRateEx2 {

    public static void main(String[] args) {
        double rating = 5.4;
        String status;

        if (rating >= 9) {
            status = "'어바웃타임'";
        } else if (rating >= 8) {
            status = "'어바웃타임'\n'토이스토리'";
        } else {
            status = "'니모를 찾아서'";
        }
        System.out.println( status + "을 추천합니다");
    }
}
