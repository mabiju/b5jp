package r_inheritance_n_constructor;

class GrandDad {
    GrandDad() {
        System.out.println("Calling default constructor from GrandDad Class.");
    }

    GrandDad(int a) {
        System.out.println("Calling parameterized constructor from GrandDad class with value of a = " + a);
    }
}

class Dad extends GrandDad {
    Dad() {
        System.out.println("Calling default constructor from Dad Class.");
    }

    Dad(int a, int b) {
        super(a);
        System.out.println(
                "Calling parameterized constructor from Dad class with value of a = " + a + " value of b = " + b);
    }
}

class Child extends Dad {
    Child() {
        System.out.println("Calling default constructor from Child Class.");
    }

    Child(int a, int b, int c) {
        super(a, b);
        System.out.println("Calling parameterized constructor from Child class with value of a = " + a
                + " value of b = " + b + " value of c = " + c);
    }
}

public class a_multilevel_use_of_constructor {
    public static void main(String[] args) {
        /*
         * GrandDad gd1 = new GrandDad();
         * GrandDad gd2 = new GrandDad(10);
         * 
         * Dad d1 = new Dad();
         * Dad d2 = new Dad(23,45);
         * 
         * Child c1 = new Child();
         * Child c2 = new Child(45,67,90);
         */

        new Child();
        new Child(76, 86, 41);
    }
}
