
package javaapplication12;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;



public class JavaApplication12 {

    
    public static void main(String[] args) throws IOException {
        
        
        File f= new File("E:\\j60 practice");
        f.mkdir();

        File f1=new File("E:\\j60 practice\\vijay.txt"); 
         f1.createNewFile();

        try (FileWriter f2 = new FileWriter("E:\\j60 practice")) {
            f2.write("hello guys ");
            f2.write("bye");
        }
    }
}
