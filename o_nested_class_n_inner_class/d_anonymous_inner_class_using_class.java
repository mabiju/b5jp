package o_nested_class_n_inner_class;

abstract class Student{
    abstract void study();
}

public class d_anonymous_inner_class_using_class {
    public static void main(String[] args) {
        Student ram = new Student() {
            void study()
            {
                System.out.println("Ram is studying......");
            }
        };
        ram.study();
    }
}


/* 
Here a class is created, but its name is decided by the compiler, which extends the student class and provides the implmentation of the study() method. An object of the anonymous class is created that is reffered to by 'ram' a reference variable of Student type.
*/