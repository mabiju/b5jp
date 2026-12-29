// we need to create a file before running this program.
package zb_file_open;

import java.io.File;
import java.awt.Desktop;

public class a_file_open_desktop {
    public static void main(String[] args) {
        try {
            // file class having file as argument
            File file = new File("/Users/vijayamalla/Desktop/STC/B5JP/zb_file_open/sanothimi.txt");

            // check if Desktop is supported by platform or not
            if(!Desktop.isDesktopSupported()){
                System.out.println("This file cannot be opened.");
                return;
            }
            Desktop desktop = Desktop.getDesktop();

            // checks file exists or not
            if(file.exists()){
                // opens the specified file
                desktop.open(file);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
