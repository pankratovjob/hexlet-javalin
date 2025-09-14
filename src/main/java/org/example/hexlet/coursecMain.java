package org.example.hexlet;

import io.javalin.Javalin;
import io.javalin.rendering.template.JavalinJte;
import static io.javalin.rendering.template.TemplateUtil.model;
import org.example.hexlet.model.Course;
import org.example.hexlet.dto.courses.CoursePage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public class coursecMain {
     public static void main (String[] args) {

         //create data
         var courses = new ArrayList<Map<String,String>>();

         Map<String,String> phpCourse = Map.of(
           "name", "PHP traning",
           "description", "Traning for developer by php"
         );

         Map<String, String> reactCourse = Map.of(
           "name", "React traning",
           "description", "Traning for web develop frontenda"
         );

         courses.add(phpCourse);
         courses.add(reactCourse);

         System.out.println(courses.toString());

         System.out.println(reactCourse.get("name"));

         List coursesList = new ArrayList<Course>();
         var reactIsCourse = new Course(reactCourse.get("name"), reactCourse.get("description"));
         var phpIsCourse = new Course(phpCourse.get("name"), phpCourse.get("description"));

         coursesList.add(reactIsCourse);
         coursesList.add(phpIsCourse);

         //create connection

         var app = Javalin.create(config -> {
             config.bundledPlugins.enableDevLogging();
             config.fileRenderer(new JavalinJte());
         });

         app.get("/", ctx -> ctx.render("index.jte"));

         app.get("/courses/{id}", ctx -> {
             var id = ctx.pathParam("id");
             var page = new CoursePage(coursesList, "ZAGALOVOK");
             ctx.render("index.jte", model("page", page));
         });

         app.start(7070);


     }
}
