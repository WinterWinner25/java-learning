package myio.mybyteststream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class demo3 {
    public static void main(String[] args) throws IOException {
        FileOutputStream fos=new FileOutputStream("src\\myio\\a.txt");

//        fos.write(97);
//        fos.write(98);

        byte[] bytes={97,98,99,100,101};
//        fos.write(bytes);

        fos.write(bytes,1,2);

        fos.close();
    }
}
