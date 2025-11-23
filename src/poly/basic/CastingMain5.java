/*package poly.basic;

import poly.basic.Parent;
import poly.basic.Child;

public class CastingMain5 {

    public static void main(String[] args) {
        Parent parent1 = new Parent();
        call(parent1);

        Parent parnent2 = new Child();
        System.out.println("parent1 호출");
        call(panent2);
    }
    private  static void call(Parent parent) {
        //Child인스턴스인 경우 childMethod()실행
/*        if(parent instanceof Child /*child){
            System.out.println("Child 인스턴스 맞음");
            /*Child child = (Child) parent;*/ //인스턴스 맞는경우 직접 캐스팅하는 코드를 생략할 수 있다. 자바 16이상에서만 변수 선언까지 가능
 /*           child.childMethod();
        } else{
            System.out.println("Child 인스턴스 아님");
        }
    }
} 다시*/