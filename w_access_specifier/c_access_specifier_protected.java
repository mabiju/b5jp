package w_access_specifier;

class Calc{
    protected int sum(int a, int b){
        return (a+b);
    }
}

// accessible within same directory with non sub class
/* public class c_access_specifier_protected {
    public static void main(String[] args) {
        Calc c1= new Calc();
        System.out.println("The sum = " + c1.sum(12,45));
    }
} */

// accessible within same directory with sub class
public class c_access_specifier_protected extends Calc {
    public static void main(String[] args) {
        Calc c1= new Calc();
        System.out.println("The sum = " + c1.sum(12,45));
    }
}
