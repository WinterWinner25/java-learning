package myio.myteststream2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Random;

public class demo1 {
    public static void main(String[] args) throws IOException {
        FileInputStream fis=new FileInputStream("src\\myio\\a.txt");

        int b1 = fis.read();
        System.out.println((char)b1);


        int b2=fis.read();
        System.out.println((char)b2);

        int b3=fis.read();
        System.out.println((char)b3);

        int b4=fis.read();
        System.out.println((char)b4);

        int b5=fis.read();
        System.out.println((char)b5);

        fis.close();
    }
}
