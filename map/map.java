package map;

import java.util.*;

public class map {
    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        // put()
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");
        System.out.println("After put(): " + map);

        // get()xD				
        System.out.println("get(2): " + map.get(2));

        // containsKey()
        System.out.println("containsKey(1): " + map.containsKey(1));

        // containsValue()
        System.out.println("containsValue(\"Java\"): " + map.containsValue("Java"));

        // size()
        System.out.println("size(): " + map.size());

        // isEmpty()
        System.out.println("isEmpty(): " + map.isEmpty());

        // putIfAbsent()
        map.putIfAbsent(4, "JavaScript");
        System.out.println("After putIfAbsent(): " + map);

        // replace()
        map.replace(2, "Django");
        System.out.println("After replace(): " + map);

        // keySet()
        System.out.println("keySet(): " + map.keySet());

        // values()
        System.out.println("values(): " + map.values());

        // entrySet()
        System.out.println("entrySet(): " + map.entrySet());

        // Iterating using entrySet()
        System.out.println("\nIterating Map:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // remove()
        map.remove(3);
        System.out.println("\nAfter remove(3): " + map);

        // clear()
        map.clear();
        System.out.println("After clear(): " + map);

        // isEmpty() after clear
        System.out.println("isEmpty(): " + map.isEmpty());
    }
}