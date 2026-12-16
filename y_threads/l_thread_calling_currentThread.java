/* Write a Java program to demonstrate the concept of a calling thread
using the currentThread() method. Display the name and priority of 
the currently executing thread.*/
package y_threads;

public class l_thread_calling_currentThread {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();

        System.out.println("Current Thread Name : " + t.getName());
        System.out.println("Current Thread Priority : " + t.getPriority());
    }
}
