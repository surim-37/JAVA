package access.a;

public class AccessData {

    public int publicField;
    int defaultField;
    private  int privateField;

    public  void puvlicMethod(){ //이게 매서드
        System.out.println("publicMethod호출" + publicField);
    }
    public void defaultMethod(){
        System.out.println("defaultMethod" +defaultField);
    }
    public void privateMethod(){
        System.out.println("privateMethod" +privateField);
    }
    public void innerAccess(){ //자기자신에게 접근
        System.out.println("내부호출");
        publicField =100;
        defaultField = 200;
        privateField = 300;
        puvlicMethod(); //매서드
        defaultMethod();
        privateMethod();
    }

}
