package access.a;

public class AccessInnerMain {
    public static void main(String[] args) {

        AccessData data = new AccessData();
        data.publicField = 1;
        data.puvlicMethod();

        data.defaultField = 2;
        data.defaultMethod();

        /*data. privateFiled = 3;
        data. pricateMethod();*/

        data.innerAccess();

    }
}
