package oop.construct;

public class MemberInit {
    String name;
    int age;
    int grade;

    void initMember(String name, int age, int grade) {
        this.name = name; //위의 name 멤버변수 (지역(매개)변수와 같을 때)
        this.age = age; //this = 인스턴스 자신
        this.grade = grade;

    }
}
