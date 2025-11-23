package extends1.poly.ex1;

public class AnimalSoundMain {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        Cow cow = new Cow();

        System.out.println("동물 소리 테스트 시작");
        dog.sound();
        System.out.println("동물 소리 테스트 종료");

        System.out.println("동물 소리 테스트 시작");
        cat.sound();
        System.out.println("동물 소리 테스트 종료");
        //for문:다른 클래스라서 private static void soundCaw(Caw caw) 다른 클래스랑 공유 불가
        //배열: Caw[] cawArr = {caw,caw1,caw2} 카우끼리는 되는데 다른 타입은 못넣는다
    }
}
