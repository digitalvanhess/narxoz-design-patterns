package edu.narxoz.galactic;

import edu.narxoz.galactic.bodies.Planet;
import edu.narxoz.galactic.bodies.SpaceStation;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.dispatcher.Result;
import edu.narxoz.galactic.drones.HeavyDrone;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.task.DeliveryTask;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Galactic Drone Delivery System ===\n");

        Planet earth = new Planet("Earth", 0, 0, "Nitrogen-Oxygen");
        SpaceStation iss = new SpaceStation("ISS", 100, 50, 5);

        Cargo heavyCargo = new Cargo(15.0, "Medical supplies");

        LightDrone lightDrone = new LightDrone("LIGHT-01", 10.0);  // max 10 кг
        HeavyDrone heavyDrone = new HeavyDrone("HEAVY-01", 20.0);  // max 20 кг

        DeliveryTask task = new DeliveryTask(earth, iss, heavyCargo);

        Dispatcher dispatcher = new Dispatcher();

        System.out.println("--- Step 1: Trying to assign heavy cargo to LightDrone ---");
        Result result1 = dispatcher.assignTask(task, lightDrone);
        System.out.println("Result: " + (result1.ok() ? "SUCCESS" : "FAILED"));
        System.out.println("Reason: " + result1.reason());
        System.out.println("Light Drone Status: " + lightDrone.getStatus());
        System.out.println("Task State: " + task.getState());
        System.out.println();

        System.out.println("--- Step 2: Assigning to HeavyDrone ---");
        Result result2 = dispatcher.assignTask(task, heavyDrone);
        System.out.println("Result: " + (result2.ok() ? "SUCCESS" : "FAILED"));
        System.out.println("Reason: " + result2.reason());
        System.out.println("Heavy Drone Status: " + heavyDrone.getStatus());
        System.out.println("Task State: " + task.getState());
        System.out.println();

        System.out.println("--- Step 3: Estimated Delivery Time ---");
        double estimatedTime = task.estimateTime();
        double distance = earth.distanceTo(iss);
        System.out.println("Distance: " + String.format("%.2f", distance) + " km");
        System.out.println("Drone Speed: " + heavyDrone.speedKmPerMin() + " km/min");
        System.out.println("Estimated Time: " + String.format("%.2f", estimatedTime) + " minutes");
        System.out.println();

        System.out.println("--- Step 4: Completing Delivery ---");
        Result result3 = dispatcher.completeTask(task);
        System.out.println("Result: " + (result3.ok() ? "SUCCESS" : "FAILED"));
        System.out.println("Reason: " + result3.reason());
        System.out.println("Heavy Drone Status: " + heavyDrone.getStatus());
        System.out.println("Task State: " + task.getState());
        System.out.println();

        System.out.println("=== Delivery Complete! ===");
    }
}
