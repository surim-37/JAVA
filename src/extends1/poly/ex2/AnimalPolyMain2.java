package extends1.poly.ex2;

public class AnimalPolyMain2 {
    public static void main(String[] args) {

        Animal dog = new Dog(); //Dog도 되고 Animal도 있다
        Animal cat = new Cat();
        Cow cow = new Cow();
        Animal[] animalArr= {dog, cat, cow}; //배열

        for (Animal animal : animalArr) { //for each문 배열 for 다 다시보기
            System.out.println("동물 소리 테스트 시작");
            animal.sound();
            System.out.println("동물 소리 테스트 종료");
        }
    }
}
