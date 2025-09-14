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
        mapString2.put("puska","vkusnii");
        System.out.println(mapString);
        listString.add(mapString);
        listString.add(mapString2);
        System.out.println(listString.toString());
        System.out.println(listString.get(1));

        System.out.println("Start");
        var targetM = listString.get(0).get("bulka");
         var i = 0;
        for (var el : listString) {
            if (el.get("puska") != null) {
                System.out.println("ttt " + el);

                break;
            }
            i++;
        }

        System.out.println("answer " + listString.get(i));

        //start testing
        String ctx = "2";
        var list = new ArrayList<Map<String, String>>();

        Map<String, String> google = Map.of(
                "id", "1",
                "name", "Google",
                "telephone", "12345678"
        );

        Map<String, String> vtb = Map.of(
                "id", "2",
                "name", "vtb",
                "telephone", "23445678"
        );

        Map<String, String> renik = Map.of(
                "id", "3",
                "name", "renik",
                "telephone", "45645678"
        );

        list.add(google);
        list.add(vtb);
        list.add(renik);

        System.out.println(list.toString());


        for (var el: list) {

            for (Map.Entry<String, String> entry: el.entrySet()) {
                if(entry.getKey().equals("id")) {
                    System.out.println("true - " + entry.getKey());
                    if (entry.getValue().equals(ctx)) {
                        System.out.println("WINNER - " + el);
                    }
                }
                else {
                    System.out.println("false - " + entry.getKey());
                }
            }



        }








    }

}
