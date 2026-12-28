package za_file_io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class h_file_copy_ch {
    public static void main(String[] args) throws IOException {
        // existing file
        // creating FileInputStream object
        // first of all you need to crate a new file name "ram.txt" and put some content
        File file = new File("/Users/vijayamalla/Desktop/STC/B5JP/za_file_io/ram.txt");

        FileInputStream fis = new FileInputStream(file);

        byte bytes[] = new byte[(int) file.length()];

        // reading data from the ile
        fis.read(bytes);

        // writing data to another file
        File out = new File("/Users/vijayamalla/Desktop/STC/B5JP/za_file_io/ram_copy.txt");

        try (FileOutputStream outputStream = new FileOutputStream(out)){
            // writing data to the file
            outputStream.write(bytes);
            outputStream.flush();
        } catch (IOException e) {
            System.out.println("Something went wrong.");
        }
        System.out.println("Data copied successfully.");
        fis.close();
    }
}
