package edu.narxoz.galactic.factory;

import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.drones.HeavyDrone;

public final class DroneFactory {

    private DroneFactory() {
    }

    public static Drone createLight(String id, double maxPayloadKg) {
        return new LightDrone(id, maxPayloadKg);
    }

    public static Drone createHeavy(String id, double maxPayloadKg) {
        return new HeavyDrone(id, maxPayloadKg);
    }
}
