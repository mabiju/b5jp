package zb_file_open;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class c_file_open_bufferedreader {
    public static void main(String[] args) {
        try {
            File file = new File("/Users/vijayamalla/Desktop/STC/B5JP/zb_file_open/sanothimi.txt");

            // creating a buffer reader input stream
            BufferedReader br = new BufferedReader(new FileReader(file));
            System.out.println("Contents in the file:");
            int i = 0;
            while ((i = br.read()) !=-1) {
                // prints the contents of the file
                System.out.print((char)i);
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
