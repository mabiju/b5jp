/* Write a program in java to send teachers id, name, address, department and salary as user input parametes through constructor and display the teachers details using BufferedReader Console IO. 
 */
package z_console_io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Teacher{
    int id, salary;
    String name, address, department;

    public Teacher(int id, int salary, String name, String address, String department) {
        this.id = id;
        this.salary = salary;
        this.name = name;
        this.address = address;
        this.department = department;
    }
    void displayDetails(){
        System.out.println("Teacher's ID = " + id);
        System.out.println("Teacher's salary = " + salary);
        System.out.println("Teacher's name = " + name);
        System.out.println("Teacher's address = " + address);
        System.out.println("Teacher's department = " + department);
    }
}

public class m_bufferedreader_teacher_details {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Please enter the following details for a teacher:");
        System.out.println("Enter teacher's id:");
        int t_id = Integer.parseInt(reader.readLine());

        System.out.println("Enter teacher's salary:");
        int t_salary = Integer.parseInt(reader.readLine());

        System.out.println("Enter teacher's name:");
        String t_name = reader.readLine();

        System.out.println("Enter teacher's address:");
        String t_address = reader.readLine();

        System.out.println("Enter teacher's department:");
        String t_department = reader.readLine();

        Teacher t1 = new Teacher(t_id, t_salary, t_name, t_address, t_department);
        System.out.println("\nDisplaying the details of Teacher:");
        t1.displayDetails();
    }
}
