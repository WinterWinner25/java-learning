package mycollection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionDemo3 {
    public static void main(String[] args) {
        Collection<String> coll=new ArrayList<>();
        coll.add("aaa");
        coll.add("bbb");
        coll.add("ccc");
        coll.add("ddd");

        Iterator<String> it=coll.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        Iterator<String> it2=coll.iterator();
        while(it2.hasNext()){
            System.out.println(it2.next());
        }
    }
}


