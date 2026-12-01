package o_nested_class_n_inner_class;

// outer class
public class e_static_nested_class {
    static int roll = 90;

    // static nested clss
    static class NestedClass{
        void display()
        {
            System.out.println("Roll number = " + roll);
        }
    }

    public static void main(String[] args) {
        e_static_nested_class.NestedClass nobj = new e_static_nested_class.NestedClass();
        nobj.display();
    }
}
/* 
you need to create the instance of static nested class because it has instance method showRoll(). 
But you don't need to create the object of the Outer class because the nested class is static and static properties, 
methods, or classes can be accessed without an object. 
*/

