package cond.ex;

public class DollarEx {

    public static void main(String[] args) {
        int dollar = 10;

        if (dollar < 0) {
            System.out.println("잘못된 금액입니다");
        } if (dollar == 0) { //else if 가능
            System.out.println("환전할 금액이 없습니다");
        } if (dollar > 0) { //그냥 else로 가능
            System.out.println("환전금액은" + dollar*1300 +"입니다");
        } //int won = dollar * 1300; //System. out.println("환전금액은" + won + "원 입니다."
    }
}
