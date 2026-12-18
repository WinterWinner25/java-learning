package mylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListDemo3 {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");

        //迭代器遍历
        Iterator<String> it=list.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        //增强for遍历
        for (String s : list) {
            System.out.println(s);
        }

        //lambda表达式遍历
        list.forEach(s-> System.out.println(s));

        //普通for循环
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }

        //列表迭代器
        ListIterator<String> lt=list.listIterator();
        while(lt.hasNext()){
            String s=lt.next();
            if("b".equals(s)){
                lt.add("f");
            }

        }
        System.out.println(list);
    }
}
