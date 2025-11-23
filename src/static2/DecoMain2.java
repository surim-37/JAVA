package static2;

public class DecoMain2 {
    public static void main(String[] args) {
        String s = "hello java";
        String deco= DecoUtil2.deco(s);

        System.out.println("before:" +s);
        System.out.println("after:" +deco);
    }
}
//static이 붙은 정적 메서드는 개게 생성없이 클래스명 + .+ 메서드 명으로 바로 호출 가능
//불필요한 객체 생성 없이 메서드 사용