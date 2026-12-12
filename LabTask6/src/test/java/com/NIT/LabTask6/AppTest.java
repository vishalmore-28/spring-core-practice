package com.NIT.LabTask6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.NIT.LabTask6.model.GamingTournament;
import com.NIT.LabTask6.model.RailwayCoach;
import com.NIT.LabTask6.model.Restaurant;
import com.NIT.LabTask6.model.SmartHome;
import com.NIT.LabTask6.model.SpaceMission;
import com.NIT.LabTask6.validation.CollectionValidator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests for Spring XML collection injection and validation guards.
 */
class AppTest {

    @Test
    void injectsAllFiveCollectionBeansCleanly() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            SmartHome smartHome = ctx.getBean("Task1", SmartHome.class);
            assertEquals(List.of("TV", "AC", "Light", "Fan"), smartHome.getDevices());
            assertEquals("Living Room", smartHome.getDeviceLocations().get("TV"));

            Restaurant restaurant = ctx.getBean("Task2", Restaurant.class);
            assertTrue(restaurant.getAvailableCuisines().contains("Maharashtrian"));
            assertEquals("190", restaurant.getItemPrices().get("Paneer"));

            RailwayCoach coach = ctx.getBean("Task3", RailwayCoach.class);
            assertTrue(coach.getPassengers().contains("Vaibhav"));
            assertEquals("U18", coach.getSeatPassengers().get("Vaibhav"));

            GamingTournament tournament = ctx.getBean("Task4", GamingTournament.class);
            assertEquals(List.of("Abhi", "Shiv", "Ravi"), tournament.getPlayers());
            assertEquals("100", tournament.getTeamScores().get("Team A"));

            SpaceMission mission = ctx.getBean("Task5", SpaceMission.class);
            assertEquals("Commander", mission.getCrewRoles().get("Abhi"));
            assertEquals(4, mission.getMissionStages().size());
        }
    }

    @Test
    void rejectsEmptyOrBlankCollectionEntries() {
        assertThrows(IllegalArgumentException.class,
                () -> CollectionValidator.requireNonEmptyList(List.of(), "devices"));
        assertThrows(IllegalArgumentException.class,
                () -> CollectionValidator.requireNonEmptyVector(new Vector<>(List.of("  ")), "modes"));
        assertThrows(IllegalArgumentException.class,
                () -> CollectionValidator.requireNonEmptySet(Set.of(""), "rooms"));
        assertThrows(IllegalArgumentException.class,
                () -> CollectionValidator.requireNonEmptyMap(Map.of("key", " "), "scores"));
    }
}
