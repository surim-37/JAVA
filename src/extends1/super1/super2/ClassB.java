package extends1.super1.super2;

public class ClassB extends ClassA{

    public ClassB(int a){
        this(a,0);//원래 부모 생성자를 적어야한다 but매개변수 없는 기본 생성자 생략 가능
        System.out.println("B생성자 a="+a);
    } //여기서의 this= 다른 생성자를 호출해줘

    public ClassB(int a, int b){
        super();//생략가능
        System.out.println("B생성사 a="+a+"b= "+b);
    }
}
