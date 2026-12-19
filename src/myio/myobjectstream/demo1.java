package myio.myobjectstream;

import java.io.*;

public class demo1 {
    public static void main(String[] args) throws IOException{
        Student stu=new Student("a",16);

        ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("src\\myio\\a.txt"));

        oos.writeObject(stu);

        oos.close();
    }
}
