package myio.myobjectstream;

import java.io.*;

public class demo2 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois=new ObjectInputStream(new FileInputStream("src\\myio\\a.txt"));

        Object o=ois.readObject();

        System.out.println(o);

        ois.close();
    }
}
