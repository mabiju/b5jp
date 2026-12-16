package y_threads;

public class k_thread_calling_thread {
    public void call(String msg){
        System.out.print("The message is : [" + msg);
        try {
            System.out.println("]");
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted....");
        }
    }
    public static void main(String[] args) {
        k_thread_calling_thread obj = new k_thread_calling_thread();
        obj.call("Hello Sanothimi");
        System.out.println("This runs after executing thread and function.");
    }
}
