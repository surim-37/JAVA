package variable;

public class Var8 {

    public static void main(String[] args) {
        //정수
        byte b = 127; // -128 ~ 127 // 잘안씀 파일에는 쓰는 경우가 종종 있다ㅍ
        short s = 32767; // -32,768 ~ 32,767 // 잘안씀
        int i = 2147483647; // -2,147,483,648 ~ 2,147483,647 (약 20억) // 기본 정수 설정
        long l = 922337236854775807L; // -저만치~ +저만치
        //뒤에 l붙여줘야함

        //실수
        float f = 10.0f; // f붙여줘야함 기본이 double이기 때문에, 오류가 많이 뜬다 얘는 // 잘안씀
        double d = 10.0; // float 가 정밀도가 더 높다
        // String s = 문자열 표현, 메모리 사용량이 문자 길이에 따라 동적으로 달라짐
    }
}
