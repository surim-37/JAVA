package static2;

import static static2.DecoData.staticCall;
import static static2.DecoData.*;

public class DecoDataMain {
    public static void main(String[] args) {
        System.out.println("1.정적 호출");
        DecoData.staticCall(); //import 쓰더라도 그냥 클래스명 호출 그대로 해도 된다
        staticCall();
        staticCall();


        System.out.println("2.인스턴스 호출1");
        DecoData data1 = new DecoData();
        data1.instanceCall();

        System.out.println("3.인스턴스 호출1");
        DecoData data2 = new DecoData();
        data2.instanceCall();


        staticCall(data1);

        DecoData data3 = new DecoData();
        staticCall(); //인스턴스를 통한 접근 static에 //but인스턴스 소속인것처럼 보이니까 하지 않는 것이 관례

        staticCall(); //클래스를 통한 접근
    }
}
