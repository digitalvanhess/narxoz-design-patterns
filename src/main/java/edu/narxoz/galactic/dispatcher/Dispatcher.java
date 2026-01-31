package edu.narxoz.galactic.dispatcher;

import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.DroneStatus;
import edu.narxoz.galactic.task.DeliveryTask;
import edu.narxoz.galactic.task.TaskState;

public class Dispatcher {

    public Result assignTask(DeliveryTask task, Drone drone) {
        // Проверка на null
        if (task == null || drone == null) {
            return new Result(false, "Task and drone cannot be null");
        }

        // Проверка: дрон должен быть IDLE
        if (drone.getStatus() != DroneStatus.IDLE) {
            return new Result(false, "Drone is not idle");
        }

        // Проверка: вес груза не должен превышать грузоподъемность
        if (task.getCargo().getWeightKg() > drone.getMaxPayloadKg()) {
            return new Result(false, "Cargo weight exceeds drone capacity");
        }

        // Проверка: задача должна быть в статусе CREATED
        if (task.getState() != TaskState.CREATED) {
            return new Result(false, "Task is not in CREATED state");
        }

        // Все проверки прошли - назначаем задачу
        task.setState(TaskState.ASSIGNED);
        task.setAssignedDrone(drone);
        drone.setStatus(DroneStatus.IN_FLIGHT);

        return new Result(true, "");
    }

    public Result completeTask(DeliveryTask task) {
        // Проверка на null
        if (task == null) {
            return new Result(false, "Task cannot be null");
        }

        // Проверка: задача должна быть ASSIGNED
        if (task.getState() != TaskState.ASSIGNED) {
            return new Result(false, "Task is not assigned");
        }

        // Проверка: дрон должен быть назначен
        Drone drone = task.getAssignedDrone();
        if (drone == null) {
            return new Result(false, "No drone assigned to task");
        }

        // Проверка: дрон должен быть в полете
        if (drone.getStatus() != DroneStatus.IN_FLIGHT) {
            return new Result(false, "Drone is not in flight");
        }

        // Завершаем задачу
        task.setState(TaskState.DONE);
        drone.setStatus(DroneStatus.IDLE);

        return new Result(true, "");
    }
}
