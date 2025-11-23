package cond.ex;

public class DistanceEx2 {

    public static void main(String[] args) {
        int distance = 52;
        String status;

        if (distance<=1) {
            status = "도보";
        } else if (distance <= 10){
            status = "자전거";
        }else if (distance <= 100) {
            status = "자동차";
        } else {
            status = "비행기";
        }
        System.out.println(status + "를 이용하세요");
    }
}
