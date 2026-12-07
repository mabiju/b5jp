/* 
In Java, Garbage Collection is an automatic memory management process that identifies and removes objects that are no longer being used by Java Application.

When we create objects in Java, they occupy memory in the Heap. When those objets are no longer reachable or needed by the program, the Garbage Collector can reclaim their memory. It is automatically managed by Java Virtual Machine (JVM).
*/
package m_garbage_colllection;

public class a_garbage_collection {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println("Name = " + s1.name);
    }
}

class Student{
    String name = "Ram";
}

/* 
1. new Student() creates an object s1
2. The object s1 is stored in Heap memory
3. Object s1 holds a reference to that object.
4. When object becomes unreachable, it bocomes eligible for garbage collection
*/


/* 
Uses:
1. Automatic memory management
2. Prevention of memory leak.
3. Application stability.
*/
