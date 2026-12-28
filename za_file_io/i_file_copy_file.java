package za_file_io;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class i_file_copy_file {
    public static void copyFile(){
        try {
            FileInputStream fpin = new FileInputStream("/Users/vijayamalla/Desktop/STC/B5JP/za_file_io/ram.txt");

            FileOutputStream fpout = new FileOutputStream("/Users/vijayamalla/Desktop/STC/B5JP/za_file_io/copyram.txt");

            byte[] buffer = new byte[8192];

            int length = 0;
            while ((length = fpin.read(buffer,0,buffer.length)) > 0) {
                fpout.write(buffer,0,length);
            }
            fpout.flush();
            fpout.close();
            fpin.close();

        } catch (IOException e) {
            System.out.println("Error : " + e);
        }
    }
    public static void main(String[] args) {
        copyFile();
        System.out.println("File copied successfully.");
    }
}
