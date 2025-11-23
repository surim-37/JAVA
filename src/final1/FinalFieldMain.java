package final1;

public class FinalFieldMain {

    public static void main(String[] args) {
        //final 필드 = 생성자 초기화
        System.out.println("생성자 초기화");
        ConstructInit constructInit1 =new ConstructInit(10); // 생성자 여기서 할당하면 못바꿈
        ConstructInit constructInit2 =new ConstructInit(20) ;// 할당 더 하고 싶으면 더 만들어야됌
        System.out.println(constructInit1.value);
        System.out.println(constructInit2.value);

        //final 필드 - 필드 초기화
        System.out.println("필드 초기화");
        FieldInit fieldInit1 = new FieldInit();
        FieldInit fieldInit2 = new FieldInit();
        FieldInit fieldInit3 = new FieldInit();
        FieldInit fieldInit4 = new FieldInit(); //값은 이미 정해져있다 필드에서 지정해놨다
        System.out.println(fieldInit1.value);
        System.out.println(fieldInit2.value);
        System.out.println(fieldInit3.value);

        System.out.println("상수");
        System.out.println(FieldInit.CONST_VALUE); // 클래스라 그냥 바로 접근하면 된다

    }
}
