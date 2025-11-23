package extends1.super1.super2;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class ClassC extends ClassB {

    public ClassC() {
        super(10,20);//두개 해줬으니까 밑에 생성자 호출//B는 생성자를 본인이 하나라도 정의 했기 때문에 불러지지 않는다
        //생략하면 안된다. 기본이 아니다.직접 호출 해줘야한다
        System.out.println("C 생성자");
    }
}
