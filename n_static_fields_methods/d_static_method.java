package n_static_fields_methods;

public class d_static_method {
    // static variables
    static int clzid = 27;
    static String clzName = "Sanothimi";

    // static method
    static void displayCollegeDetails()
    {
        System.out.println("\nCollge ID = " + clzid);
        System.out.println("Collge Name = " + clzName);
    }
    // instance method
    void displayCollegeInfo()
    {
        displayCollegeDetails();
    }
    public static void main(String[] args) {
        displayCollegeDetails();
        d_static_method obj = new d_static_method();
        obj.displayCollegeInfo();
    }
}
