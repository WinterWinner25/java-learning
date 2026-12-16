package mycollection;

import java.util.Collection;
import java.util.ArrayList;

public class CollectionDemo6 {
    public static void main(String[] args) {
        Collection<String> coll=new ArrayList<>();

        coll.add("a");
        coll.add("b");
        coll.add("c");

        for (String s : coll) {
            System.out.println(s);
        }
    }
}
