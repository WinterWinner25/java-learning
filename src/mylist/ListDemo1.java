package mylist;

import java.util.List;
import java.util.ArrayList;

public class ListDemo1 {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>();

        list.add("a");
        list.add("b");
        list.add("c");

        //.add方法
        list.add(1,"d");

        //remove方法
        String remove=list.remove(1);
        System.out.println(remove);

        //set方法
        list.set(0,"q");

        //get方法
        String s=list.get(0);
        System.out.println(s);

        System.out.println(list);
    }
}
