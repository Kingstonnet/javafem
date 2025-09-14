package Datastructures;

import java.util.*;

public class collectionsDemo {

    public static void main(String[] args) {
      //  SetDemo();
       // ListDemo();
        //queueddemo();
        mapDemo();
    }

    public static void SetDemo(){
        Set fruits=new HashSet();
        fruits.add("apple");
        fruits.add("orange");
        fruits.add("apple");
        fruits.add("lemon");

        System.out.println(fruits);
        System.out.println(fruits.contains("lemon"));

        Set morefruit=Set.of("pear","raisin");
        //morefruit.add("lem");
        System.out.println(morefruit);
        var i=fruits.iterator();
        while(i.hasNext()){
            System.out.println(i.next());
        }
    }

    public static  void ListDemo(){
        List<String> fruits=new ArrayList<String>();
        fruits.add("apple");
        fruits.add("orange");
        fruits.add("apple");
        fruits.add("lemon");

        fruits.set(2,"grapes");
        System.out.println(fruits);
/*
        for(String a:fruits){
            System.out.println(a);
        }
    */
        fruits.forEach((a)-> System.out.println(a));


    }

    public static void queueddemo(){
        Queue fruits=new LinkedList();
        fruits.add("apple");
        fruits.add("orange");
        fruits.add("apple");
        fruits.add("lemon");
        System.out.println(fruits);
    }

    public static void mapDemo(){
        Map<String,Integer> fruitcategories=new HashMap<>();
        fruitcategories.put("apple",95);
        fruitcategories.put("orange",98);
        fruitcategories.put("lemon",20);
        fruitcategories.put("lemon",30);

        System.out.println(fruitcategories);

        /*
        for(Map.Entry calorieinfo:fruitcategories.entrySet()){
            System.out.println(calorieinfo.getKey());
        }
        */

        fruitcategories.forEach((k,v)-> System.out.println(k + "------" +v));
    }
}
