package o_nested_class_n_inner_class;

public class c_local_inner_class {
    int clzId = 27;
    
    void displayClzId(){
        class InnerclassThree{
            void display(){
                System.out.println("College Id = " + clzId);
            }
        }
        InnerclassThree in = new InnerclassThree();
        in.display();
    }
    public static void main(String[] args) {
        c_local_inner_class out = new c_local_inner_class();
        out.displayClzId();
    }
}
