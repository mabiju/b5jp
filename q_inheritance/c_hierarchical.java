package q_inheritance;

class Vehicle{
    void accelerate(){
        System.out.println("I'm moving towards my destination.");
    }
}
class Aeroplane extends Vehicle{
    void fly(){
        System.out.println("I'm flying....");
    }
}
class Motorbike extends Vehicle{
    void run(){
        System.out.println("I'm running....");
    }
}

public class c_hierarchical {
    public static void main(String[] args) {
        Aeroplane Boeing747 = new Aeroplane();
        Boeing747.accelerate(); // accesssing super class method
        Boeing747.fly(); // accessing own method
        // Boeing747.run(); // error

        Motorbike KawasakiNijnaH2R = new Motorbike();
        KawasakiNijnaH2R.accelerate(); // accesssing super class method
        KawasakiNijnaH2R.run(); // accesssing own method
        // KawasakiNijnaH2R.fly(); // error
    }
}
