package extends1.poly.ex2;

public class AnimalPolyMain1 {
    public static void main(String[] args) {


        Animal dog = new Dog(); //Dog도 되고 Animal도 있다
        Animal cat = new Cat();
        Cow cow = new Cow();
        soundAnimal(dog);
        soundAnimal(cat);
        soundAnimal(cow); //오버라이딩 된게 호출!!
    } //원래는 animal변수 타입이 Animal이므로 부모 클래스에서 가져오는게 맞다

    private static void soundAnimal(Animal animal){
        System.out.println("동물 소리 테스트 시작");
        animal.sound();
        System.out.println("동물 소리 테스트 종료");
    }
}
