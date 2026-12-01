package q_inheritance;

class GrandPa {
    void hi() {
        System.out.println("Hi Grand Child.");
    }
}

class Dad extends GrandPa {
    void hello() {
        System.out.println("Hello Child.");
    }
}

class Child extends Dad {
    void namaste() {
        System.out.println("Namste folks.");
    }
}

public class b_multilevel {
    public static void main(String[] args) {
        Child c1 = new Child();
        c1.namaste();
        c1.hello();
        c1.hi();
    }
}
