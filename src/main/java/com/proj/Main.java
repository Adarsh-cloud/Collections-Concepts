package com.proj;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Main {
    static void main(String[] args) {
        System.out.println("Hello");
        //function1();
        //function2();
        //function3();
        //function4();
        function5();
        function6();
    }

    private static void function6() {
    }

    private static void function5() {
        List<String> list = new ArrayList<>(List.of("Amit","Jain","Ankita","Akhila"));
        System.out.println("------------------------------");
        for (int i = 0; i <list.size() ; i++) {
            System.out.println(list.get(i));
        }
        System.out.println("---------------------------------");
        for(String str: list){
            System.out.println(str);
        }
        System.out.println("---------------------------------");
        Iterator<String> itr = list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        System.out.println("---------------------------------");
        list.forEach(n-> System.out.println(n));
        System.out.println("----------------------------------");
        list.stream().forEach(n-> System.out.println(n));
    }

    private static void function4() {
        List<String> list = new ArrayList<>(List.of("Amit","Jain"));
        System.out.println("size of list :: "+list.size());
        System.out.println("list is empty :: "+list.isEmpty());
        System.out.println("index of Jain :: "+list.indexOf("Jain"));
        System.out.println("element by index "+list.get(1));
        System.out.println("contains method :: "+list.contains("Amit"));
    }

    private static void function3() {
        List<String> list = new ArrayList<>(List.of("Amit","Jain"));
        System.out.println(list);
        list.add("Anil");
        System.out.println(list);
        List<String> list2= new ArrayList<>(Arrays.asList("Akhil","Jainfer"));
        list2.add("Soham");
        System.out.println(list2);
        System.out.println(list2);
    }

    private static void function2() {
        List<String> list = Arrays.asList("Amit","Sonu");
        System.out.println(list);
        list.add("Anil");
    }

    private static void function1() {
        List<String> list = List.of("Hello","World");
        System.out.println(list);
        list.add("Abby");
    }
}



