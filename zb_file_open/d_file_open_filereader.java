package zb_file_open;

import java.io.*;

public class d_file_open_filereader {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("/Users/vijayamalla/Desktop/STC/B5JP/zb_file_open/sanothimi.txt");

            System.out.println("Contents in the file:");
            int i = 0;
            while ((i = fr.read()) !=-1) {
                // prints the contents of the file
                System.out.print((char)i);
            }
            fr.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
