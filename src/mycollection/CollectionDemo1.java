package mycollection;

import java.util.Collection;
import java.util.ArrayList;

public class CollectionDemo1 {
    public static void main(String[] args)
    {
        /*
        public boolean add(E e)             添加
        public void clear()                 清空
        public boolean remove(E e)          删除
        public boolean contains(Object obj) 判断是否包含
        public boolean isEmpty()            判断是否为空
        public int size()                   集合长度
         */


        Collection<String> coll=new ArrayList<>();

        coll.add("aaa");
        coll.add("bbb");
        System.out.println(coll);

//        coll.clear();
//        System.out.println(coll);

        coll.remove("aaa");
        System.out.println(coll);

        boolean result=coll.contains("aaa");
        System.out.println(result);

        boolean result2=coll.isEmpty();
        System.out.println(result2);

        int size=coll.size();
        System.out.println(size);
    }
}
