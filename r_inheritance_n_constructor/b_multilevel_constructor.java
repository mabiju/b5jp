package r_inheritance_n_constructor;

class GrandDadd {
    GrandDadd() {
        System.out.println("Calling default constructor from GrandDadd Class.");
    }

    GrandDadd(int a) {
        System.out.println(
                "Calling parameterized constructor from GrandDadd class with square value of " + a + " = " + (a * a));
    }
}

class Dadd extends GrandDadd {
    Dadd() {
        System.out.println("Calling default constructor from Dadd Class.");
    }

    Dadd(int a, int b) {
        super(a);
        System.out
                .println("Calling parameterized constructor from Dadd and sum of " + a + " and " + b + " = " + (a + b));
    }
}

class Childd extends Dadd {
    Childd() {
        System.out.println("Calling default constructor from Childd Class.");
    }

    Childd(int a, int b, int c) {
        super(a, b);
        System.out.println("Calling parameterized constructor from Childd class and cube of " + a + " =" + (a * a * a));
    }
}

public class b_multilevel_constructor {
    public static void main(String[] args) {
        new Childd();
        new Childd(5, 10, 20);
    }
}
