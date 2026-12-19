package myio.mycharset;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public class demo3 {
    public static void main(String[] args) throws UnsupportedEncodingException {
        String str="ni好";
        //编码

        //utf-8
        byte[] bytes1=str.getBytes();
        System.out.println(Arrays.toString(bytes1));

        //GBK
        byte[] bytes2=str.getBytes("GBK");
        System.out.println(Arrays.toString(bytes2));


        //解码

        //utf-8
        String str1=new String(bytes1);
        System.out.println(str1);

        //GBK
        String str2=new String(bytes2,"GBK");
        System.out.println(str2);
    }
}
