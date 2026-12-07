package s_polymorphism.ii_method_overriding;

class Dad{
    // overridden method
    void cooking(){
        System.out.println("Dad is preparing meal.");
    }
}

class Son extends Dad{

    // overriding methon
    @Override 
    void cooking(){
        System.out.println("Dad's aligator is preparing meal.");
    }
}
public class a_overriding {
    public static void main(String[] args) {
        Son ram = new Son();
        ram.cooking();
    }
}
