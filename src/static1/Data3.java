package static1;

public class Data3 {
    public String name;
    public static int count;//정적변수,클래스변수

    public  Data3(String name){
        this.name = name;
        Data3.count++; //본인 클래스 내에 있기떄문에 Data3생략가능
    }
}
//클래스는 여러군데 공유되기 위해 존재