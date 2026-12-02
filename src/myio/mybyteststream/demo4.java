package myio.mybyteststream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class demo4 {
    public static void main(String[] args) throws IOException {
        FileOutputStream fos=new FileOutputStream("src\\myio\\a.txt");

        String str="abc\r\n";
        byte[] byte1=str.getBytes();
        fos.write(byte1);

        String str2="111";
        byte[] byte2=str2.getBytes();
        fos.write(byte2);

        fos.close();
    }
}
