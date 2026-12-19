package myio.myteststream2;

import java.io.*;

public class demo3 {
    public static void main(String[] args) throws IOException {
        FileInputStream fis=new FileInputStream("src\\myio\\a.txt");

        int b;
        while((b=fis.read())!=-1)
        {
            System.out.println((char)b);
        }
        fis.close();
    }
}
