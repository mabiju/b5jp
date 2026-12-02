package q_inheritance;

class Buwa{
    void hi(){
        System.out.println("Hi Child.");
    }
}

class Mua{
    void hello(){
        System.out.println("Hello Child.");
    }
}

// errord line 
// class Bachcha extends Buwa, Mua{
class Bachcha extends Buwa{
    void greetings(){
        System.out.println("Darshan, my parents.");
    }
}

public class f_multiple_problem_scenario {
    public static void main(String[] args) {
        Bachcha b1 = new Bachcha();
        b1.greetings();
        /* b1.hi();
        b1.hello(); */
    }
}
