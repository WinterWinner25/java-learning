package mycollection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Consumer;

public class CollectionDemo7 {
    public static void main(String[] args) {
        Collection<String> coll=new ArrayList<>();
        coll.add("a");
        coll.add("b");
        coll.add("c");

//        coll.forEach(new Consumer<String>(){
//            @Override
//            public void accept(String s){
//                System.out.println(s);
//            }
//        });

        //forEach()对集合中的每个元素执行一次指定的操作
        coll.forEach(s-> System.out.println(s));
    }
}
