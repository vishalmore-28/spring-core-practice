package com.NIT.LabTask6;

import com.NIT.LabTask6.model.GamingTournament;
import com.NIT.LabTask6.model.RailwayCoach;
import com.NIT.LabTask6.model.Restaurant;
import com.NIT.LabTask6.model.SmartHome;
import com.NIT.LabTask6.model.SpaceMission;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating Spring XML collection injection across
 * List, Vector, ArrayList, Set, LinkedHashSet, and Map properties.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask6/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            SmartHome smartHome = ctx.getBean("Task1", SmartHome.class);
            Restaurant restaurant = ctx.getBean("Task2", Restaurant.class);
            RailwayCoach railwayCoach = ctx.getBean("Task3", RailwayCoach.class);
            GamingTournament tournament = ctx.getBean("Task4", GamingTournament.class);
            SpaceMission spaceMission = ctx.getBean("Task5", SpaceMission.class);

            System.out.println("=== Spring Core LabTask6: XML Collection Injection ===");
            System.out.println("Task 1 -> " + smartHome);
            System.out.println("Task 2 -> " + restaurant);
            System.out.println("Task 3 -> " + railwayCoach);
            System.out.println("Task 4 -> " + tournament);
            System.out.println("Task 5 -> " + spaceMission);
        }
    }
}
