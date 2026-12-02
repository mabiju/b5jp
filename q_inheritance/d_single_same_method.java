package q_inheritance;

class BaseClass{
    void hi(){
        System.out.println("This is the method from BaseClass.");
    }
}
class DerivedClass extends BaseClass{
    void hi(){
        System.out.println("This is the method from DerivedClass.");
    }
}

public class d_single_same_method {
    public static void main(String[] args) {
        /* DerivedClass d1 = new DerivedClass();
        d1.hi(); */

        BaseClass b1 = new BaseClass();
        BaseClass d1 = new DerivedClass();

        b1.hi();
        d1.hi();
    }
}
