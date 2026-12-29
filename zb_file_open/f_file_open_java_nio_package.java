package zb_file_open;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class f_file_open_java_nio_package {
    public static void main(String[] args) {
        Path path = Paths.get("/Users/vijayamalla/Desktop/STC/B5JP/zb_file_open/sanothimi.txt");
        try {
            byte[] bs = Files.readAllBytes(path);
            List<String> strings = Files.readAllLines(path);

            System.out.println("Contents in the file:" + new String(bs));
            System.out.println("Read lines = " + strings);
 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
