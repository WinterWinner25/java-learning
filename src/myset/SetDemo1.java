package myset;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetDemo1 {
    public static void main(String[] args) {
        Set<String> s=new HashSet<>();

        s.add("a");
        s.add("b");
        s.add("d");
        s.add("c");

        System.out.println(s);

        //迭代器遍历
        Iterator<String> it=s.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        //增强for遍历
        for (String string : s) {
            System.out.println(string);
        }

        //Lambda表达式
        s.forEach(string-> System.out.println(string));
    }
}
