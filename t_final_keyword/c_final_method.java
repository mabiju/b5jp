package t_final_keyword;

class Dad {
    // overridden method
    // final void cooking() {
    void cooking() {
        System.out.println("Dad is preparing meal.");
    }
}

class Son extends Dad {
    @Override
    // overriding method
    void cooking() {
        System.out.println("Dad's Aligator is preparing meal.");
    }
}
public class c_final_method {
    public static void main(String[] args) {
        Son keta = new Son();
        keta.cooking();
    }
}
