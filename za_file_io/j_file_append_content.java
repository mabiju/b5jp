package za_file_io;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class j_file_append_content {
    public static void main(String[] args) {
        try {
            // existing file
            FileWriter fstream = new FileWriter("/Users/vijayamalla/Desktop/STC/B5JP/za_file_io/ram.txt", true);

            BufferedWriter out = new BufferedWriter(fstream);
            out.write("Kathmandu is the capital city or Nepal.");

            // closing out stream
            out.close();
        } catch (Exception e) {
            // catch exception if any
            System.err.println("Error :" + e.getMessage());
        }
    }
}
