package extends1.poly.ex2;

public class AnimalPolyMain3 {
    public static void main(String[] args) {

        //Dog도 되고 Animal도 있다
        Animal[] animalArr= {new Dog(), new Cat(), new Cow()}; //변수 선언된거 가져오기(ctrl ait N)

        for (Animal animal : animalArr) { //for each문 배열 for 다 다시보기
            soundAnimal(animal);
        }
    }

    private static void soundAnimal(Animal animal) {
        System.out.println("동물 소리 테스트 시작");
        animal.sound();
        System.out.println("동물 소리 테스트 종료");
    }
}
