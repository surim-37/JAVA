package static1;

public class DataCountMain3 {

    public static void main(String[] args) {
        Data3 data1 = new Data3("A");
        System.out.println("A="+data1.count); //클래스명에 .를 바로 사용한다 클래스에 바로 접근
//매서드 영역에서 static관리 인스턴스에서 X // 붕어빵 틀에서 관리(스태틱 붙은 곳만)
        Data3 data2 = new Data3("A"); //클래스(정적변수) 사용O
        System.out.println("A="+Data3.count);

        Data3 data3 = new Data3("A");
        System.out.println("A="+data3.count); // 지역변수(인스턴스변수) 사용 X // 코드 읽을때 힘들다
//인스턴스변수로 해도 클래스로 들어간다// 돌아는 가지만 관례상 좋지 않다


    }
}
