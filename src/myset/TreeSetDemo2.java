package myset;

import java.util.TreeSet;

public class TreeSetDemo2 {
    public static void main(String[] args) {
        Student s1=new Student("a",21);
        Student s2=new Student("b",32);
        Student s3=new Student("c",23);

        TreeSet<Student> ts=new TreeSet<>();

        ts.add(s1);
        ts.add(s2);
        ts.add(s3);

        System.out.println(ts);
    }
}
