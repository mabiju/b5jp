package y_threads;

public class f_thread_priority_set_get {
    public static void main(String[] args) {
        Thread t = new Thread("Sanothimi");
        System.out.println("Thread name = " + t.getName());
        System.out.println("Thread priority =" + t.getPriority()); // why 5?
        // 5 is the default priority of a thread.
    }
}
