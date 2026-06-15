import java.io.*;
//public class file {
//    static void main(String[] args) {
//        try {
//            FileInputStream file = new FileInputStream("data.txt");
//            int data = file.read();
//            System.out.println((char) data);
//            file.close();
//        }
//        catch (Exception e) {
//            System.out.println(e);
//        }
//    }
//}
//creation of files
import java.io.File;
import java.io.IOException;
import java.sql.SQLOutput;

public class file{
    static void main(String[] args) {
        try{
            File f=new File("D:data.txt");
            if(f.createNewFile()){
                System.out.println("File created successfully");
            }
            else{
                System.out.println("File already exists");
            }
        }catch(IOException e) {
            System.out.println("Error creating file");
        }
    }
}

