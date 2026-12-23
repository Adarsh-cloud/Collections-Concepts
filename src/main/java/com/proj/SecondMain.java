package com.proj;

import java.util.*;

public class SecondMain {
    static void main(String[] args) {

        //function1();
        function2();
    }

    private static void function2() {
        List<String> list=new ArrayList<>(List.of(new String[]{"Apple", "Mango"}));
        System.out.println(list);
        List<String> secondList = new ArrayList<>(List.of("Anupma","Jhanvi"));
        List<String> thirdList = new ArrayList<>(List.of("Abhi","Jain"));
        list.addAll(thirdList);
        System.out.println(list);
        /*
        for (String s: list){
            if(s.endsWith("e")) {
                list.remove(s);
            }
        }

         */
        Iterator<String> iterator=list.iterator();
        while(iterator.hasNext()){
            iterator.next();
            iterator.remove();
        }
        System.out.println(list);

    }

    private static void function1() {
        List<Integer> list = List.of(1,2,3);
        //list.add(4);
        List<Integer> list2= new LinkedList<>(list);
        list2.add(5);
        list2.add(0,5);
        List<Integer> list3 = new Vector<>(list2);
        list3.add(8);
        System.out.println(list3);
        list3.addAll(list3);
        System.out.println(list3);
        list3.addAll(0,new ArrayList<>(List.of(2,2,2)));
        System.out.println(list3);
        list3.set(0,1);
        System.out.println(list3);
        list3.remove(0);
        list3.remove(Integer.valueOf(5));
        System.out.println(list3);
    }
}
