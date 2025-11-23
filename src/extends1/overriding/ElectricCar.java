package extends1.overriding;

public class ElectricCar extends Car {

    @Override //옵션(필수는X), 없어도 기능은 잘 된다. BUT 코드의 명확성을 위해서// 빼도 되는데 왜 써야하는가//오타나서 새로운 기능으로 들어갔을때 오버라이딩 한 것 표식을 한 것. 컴파일 오류 내준다(에노테이션)
    public void move() {
        System.out.println("차를 빠르게 이동합니다"); //부모에서 안물려받고 재정의 - 오버라이딩
    }
    public void charge(){
        System.out.println("충전합니다");
    }
}//자식 부모의 기능을 물려받는다 move 등...
//본인에게서 찾고 찾으면 기능 -> 없으면 부모로가서 기능