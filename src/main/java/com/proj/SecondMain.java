package com.proj;

import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class SecondMain {
    static void main(String[] args) {

        function1();
    }

    private static void function1() {
        List<Integer> list = List.of(1,2,3);
        //list.add(4);
        List<Integer> list2= new LinkedList<>(list);
        list2.add(5);
        List<Integer> list3 = new Vector<>(list2);
        list3.add(8);
        System.out.println(list3);
    }
}
