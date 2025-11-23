package static2;

public class DecoUtil2 {
    public static String deco(String str){ //붕어빵 틀에 존재하는 매서드가 된것,인스턴스 없어도 된다
        String result = "*" + str + "*";
        return result;
    }
}
//굳이 객체를 힙 영역에 불러올필요가 없다
//3개 있었는데 스택?, 힙, ??메서드 클레스?? 뭐지 여기 영역?