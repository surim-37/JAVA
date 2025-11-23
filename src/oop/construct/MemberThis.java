package oop.construct;

public class MemberThis {
    String nameField;

    void initMember(String nameParameter) {
        nameField = nameParameter; //앞에 this 생략: 차피 매개변수에 같은 이름이 없다
    }
}
