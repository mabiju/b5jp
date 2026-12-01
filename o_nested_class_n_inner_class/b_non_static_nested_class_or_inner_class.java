package o_nested_class_n_inner_class;

// outer class
class OuterClass{
    void show(){
        InnerClassTwo in = new InnerClassTwo();
        in.display();
    }
    // inner class
    class InnerClassTwo{
        void display(){
            System.out.println("I'm the method from inner class two.");
        }
    }
}

public class b_non_static_nested_class_or_inner_class {
    public static void main(String[] args) {
        OuterClass out = new OuterClass();
        out.show();
    }
}
