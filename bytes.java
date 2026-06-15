 // Reading bytes(input stream)
//import java.io.FileInputStream;
//public class bytes{
//    public static void main(String[] args){
//        try{
//            FileInputStream fin = new FileInputStream("data.txt");
//            int data = fin.read();
//            System.out.println((char)data);
//            fin.close();
//        }
//        catch(Exception e){
//            System.out.println("Error reading file");
//        }
//    }
//}

// Writing bytes(output stream)
import java.io.*;
public class bytes{
    static void main(String[] args) throws Exception{
        FileOutputStream fout=new FileOutputStream("data.txt");
        String text = "Vishal Kumar Kushwaha";
        fout.write(text.getBytes());
        fout.close();
        System.out.println("Data Written successfully");
    }
}

