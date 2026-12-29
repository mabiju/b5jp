package zb_file_open;

import java.io.File;
import java.util.Scanner;

public class e_file_open_scanner {
    public static void main(String[] args) {
        try {
            File file = new File("/Users/vijayamalla/Desktop/STC/B5JP/zb_file_open/sanothimi.txt");

            // file to be scanned
            Scanner sc = new Scanner(file);

            System.out.println("Contents in the file:");
 
            // returns true iff scanner has another token
            while (sc.hasNextLine()) {
                // prints the contents of the file
                System.out.print(sc.nextLine());
            }
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
