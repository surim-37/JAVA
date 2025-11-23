package extends1.super1;

import extends1.super1.Parent;

public class Child extends Parent {

    public String value = "child";

    @Override
    public void hello(){
        System.out.println("Child.hello");

    }
    public void  call() {
        System.out.println(this.value); //this생략가능//내꺼에서 찾는거
        System.out.println(super.value);//이름에 같은 것이 자식에 있더라도 부모클래스에서 찾는 것

        this.hello();//this생략가능
        super.hello();
    }
}
