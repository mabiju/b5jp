package p_variable_length_arguments;

public class c_variable_length_arguments_string {
    // public void displayNames(String... args)
    public static void displayNames(String... args)
    {
        System.out.println("\nThe number of argument(s) = " + args.length);
        System.out.println("The elements are:");
        for (String name : args) {
            System.out.print(name + "\t");
        }
    }
    public static void main(String[] args) {
        /*
        c_variable_length_arguments_string obj = new c_variable_length_arguments_string();
        obj.displayNames();
        obj.displayNames("Ram");
        obj.displayNames("Ram","Sita");
        obj.displayNames("Sahrukh","Rani","Kajol");
        obj.displayNames("Sahrukh","Rani","Kajol","Anjali"); */


        displayNames();
        displayNames("Ram");
        displayNames("Leo","Kate");
        displayNames("Sahrukh","Rani","Kajol");
        displayNames("Sahrukh","Rani","Kajol","Anjali");
    }
}
