package org.example.hexlet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class testClass {
    public static void main(String[] args) {
        System.out.println("booom");

        var listString = new ArrayList<Map<String, String>>();
        Map mapString = new HashMap();
        Map mapString2 = new HashMap();
        mapString.put("bulka","sladkii");
        mapString2.put("bulka","vkusnii");
        System.out.println(mapString);
        listString.add(mapString);
        listString.add(mapString2);
        System.out.println(listString.toString());
        System.out.println(listString.get(1));

    }

}
