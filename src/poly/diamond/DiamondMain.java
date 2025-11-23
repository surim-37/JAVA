package poly.diamond;

public class DiamondMain {
    public static void main(String[] args) {
        InterfaceA a = new Child(); //부모는 자식을 담을 수 있다
        a.methodA();
        a.methodA();

        InterfaceB b = new Child(); //부모는 자식을 담을 수 있다
        b.methodB();
        b.methodB();
    }
}
