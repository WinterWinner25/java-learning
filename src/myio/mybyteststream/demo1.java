package myio.mybyteststream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class demo1 {
    public static void main(String[] args) throws IOException {
        FileOutputStream fos=new FileOutputStream("src\\myio\\a.txt");
        fos.write(97);
        fos.write(55);
        fos.close();
    }
}
