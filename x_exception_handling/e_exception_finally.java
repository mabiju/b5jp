package x_exception_handling;

public class e_exception_finally {
    public static void main(String[] args) {
        int dividend = 10, divisor = 0, quotient;
        try {
            quotient = dividend/divisor;
            System.out.println("The result = " + quotient);
        } catch (ArithmeticException e) {
            System.out.println("You cannot divide a non zero value by a zero" + e);
        } finally{
            System.out.println("Be careful while dividing any non zero number by zero.");
        }
    }
}
