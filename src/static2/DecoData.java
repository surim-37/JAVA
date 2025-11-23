package static2;

public class DecoData {

    private int instanceValue;
    private static int staticValue;

    public  static void staticCall(){
        //instanceValue++; // 인스턴스 변수 접근x
        //instanceMethod(); // 인스턴스 메서드 접근x

        staticValue++; // 같은 정적 변수 접근
        staticMethod();// 얘도 같은 정적 매서드 접근 // static은 static만//클래스인거지 그 하위에 포함되어있는 인스턴스는 참조값을 찾을 수 없다
    }

    public static void staticCall(DecoData data){

        data.instanceValue++;
        data.instanceMethod();
    }//외부에서 가져오는거니까 인스턴스에 접근가능 

    public  void instanceCall(){

        instanceValue++;
        instanceMethod();

        DecoData.staticValue++; //DecoData가 생략된거라 접근 가능
        DecoData.staticMethod(); //모든곳에 공용인 static을 호출가능 인스턴스는 모든곳에
    } //차피 클래스 찍고 들어가는거라서

    private  void  instanceMethod(){
        System.out.println("instanceValue="+instanceValue);
    }

    private static  void  staticMethod(){
        System.out.println("staticValue="+staticValue);
    }
}
