package zc_byte_stream;

import java.io.FileOutputStream;

public class a_fileoutputstream {
    public static void main(String[] args) {
        try {
            FileOutputStream fos = new FileOutputStream("/Users/vijayamalla/Desktop/STC/B5JP/zc_byte_stream/ram.txt");

            String str = "Hello Sita, missing you a lot.";
            byte b[] = str.getBytes();
            fos.write(b);
            System.out.println("File created and data has been written successfully.");
            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
