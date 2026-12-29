package zb_file_open;

import java.io.File;
import java.io.FileInputStream;

public class b_file_open_fileinputstream {
    public static void main(String[] args) {
        try {
            File file = new File("/Users/vijayamalla/Desktop/STC/B5JP/zb_file_open/sanothimi.txt");

            // opens a connectio to an actual file
            FileInputStream fis = new FileInputStream(file);
            System.out.println("Contents in the file:");
            int i = 0;
            while ((i = fis.read()) !=-1) {
                // prints the contents of the file
                System.out.print((char)i);
            }
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
