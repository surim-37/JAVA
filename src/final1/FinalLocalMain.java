package final1;

public class FinalLocalMain {
    public static void main(String[] args) {
        //final지역변수
        final int data1;
        data1 = 10; // 최초 한번만 할당 가은
        //data= 20: // 컴파일 오류

        //final 지역변수2
        final int data2 = 10; //값을 바로 넣음
        //data2 = 20; 컴파일 오류
        method(10);
    }
    //final매개변수
    static void method(final int paramiter){ //위에서 들어온 10 값은 못바꾼다
        //paramiter =20; 넘어온 10을 중간에 값을 못바꾼다 // 값이 한번 들어오면 끝이라는 뜻

    }
}
