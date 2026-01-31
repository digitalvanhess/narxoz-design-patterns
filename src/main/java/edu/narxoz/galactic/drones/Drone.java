package edu.narxoz.galactic.drones;

public abstract class Drone {
    private String id;
    private DroneStatus status;
    private double maxPayloadKg;

    protected Drone(String id, double maxPayloadKg) {
        if (maxPayloadKg <= 0) {
            throw new IllegalArgumentException("Max payload must be positive");
        }
        this.id = id;
        this.maxPayloadKg = maxPayloadKg;
        this.status = DroneStatus.IDLE;  // Начальный статус
    }

    public String getId() {
        return id;
    }

    public DroneStatus getStatus() {
        return status;
    }

    public double getMaxPayloadKg() {
        return maxPayloadKg;
    }

    // Public setter для изменения статуса
    public void setStatus(DroneStatus status) {
        this.status = status;
    }

    // Абстрактный метод - каждый тип дрона имеет свою скорость
    public abstract double speedKmPerMin();
}
