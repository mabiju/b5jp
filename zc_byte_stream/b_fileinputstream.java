package zc_byte_stream;

import java.io.FileInputStream;

public class b_fileinputstream {
    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("/Users/vijayamalla/Desktop/STC/B5JP/zc_byte_stream/ram.txt");

            System.out.print("Data in file = ");

            int ch = fis.read();

            while (ch != -1) {
                System.out.print((char)ch);
                ch = fis.read();
            }
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
