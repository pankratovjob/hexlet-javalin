package org.example.hexlet;

import io.javalin.Javalin;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import io.javalin.rendering.template.JavalinJte;

public class HelloWorld {
    public static void main(String[] args) {
        var companies = new ArrayList<Map<String, String>>();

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

        companies.add(google);
        companies.add(vtb);
        companies.add(renik);

        // Создаем приложение
        var app = Javalin.create(config -> {
            config.bundledPlugins.enableDevLogging();
            config.fileRenderer(new JavalinJte());
        });
        // Описываем, что загрузится по адресу /
        app.get("/", ctx -> ctx.result("Hello World"));

        app.get("/hello", ctx -> {
            var name = ctx.queryParamAsClass("name", String.class).getOrDefault("Hello, World!");
            ctx.result(name);
        });

        app.get("/users/{id}/post/{postId}", ctx -> {
            var userId = ctx.pathParam("id");
            var postId = ctx.pathParam("postId");
            ctx.result("user id = " + userId + "  postId = " + postId);
        });

        app.get("/company/{id}", ctx -> {
           var targetId = ctx.pathParam("id");


           Map result = new HashMap<String, String>();
           for (var el: companies) {
               for (Map.Entry<String, String> entry : el.entrySet()) {
                    if(entry.getKey().equals("id") && entry.getValue().equals(targetId)) {
                        result = el;
                   }
               }
           }

           if (result.isEmpty()) {
               ctx.status(404);
           }

           ctx.json(result);

        });



        app.start(7070); // Стартуем веб-сервер
    }
}