import edu.narxoz.galactic.bodies.Planet;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.dispatcher.Result;
import edu.narxoz.galactic.drones.HeavyDrone;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.task.DeliveryTask;

public class Main {
    public static void main(String[] args) {
        System.out.println("Galactic Delivery Drones System\n");

        Planet earth = new Planet("Earth", 0, 0, "Nitrogen-Oxygen");
        Planet mars = new Planet("Mars", 10, 10, "Carbon Dioxide");

        Cargo heavyCargo = new Cargo(50.0, "Тяжёлое оборудование");

        LightDrone lightDrone = new LightDrone("Light-1", 10.0);
        HeavyDrone heavyDrone = new HeavyDrone("Heavy-1", 100.0);

        DeliveryTask task = new DeliveryTask(earth, mars, heavyCargo);
        Dispatcher dispatcher = new Dispatcher();

        System.out.println("1. Пробуем назначить тяжёлый груз лёгкому дрону:");
        Result r1 = dispatcher.assignTask(task, lightDrone);
        System.out.println("   OK: " + r1.ok() + ", reason: " + r1.reason());

        System.out.println("\n2. Назначаем тяжёлый груз тяжёлому дрону:");
        Result r2 = dispatcher.assignTask(task, heavyDrone);
        System.out.println("   OK: " + r2.ok() + ", reason: " + r2.reason());

        System.out.println("\n3. Время доставки:");
        System.out.println("   " + task.estimateTime() + " минут");

        System.out.println("\n4. Завершаем задачу:");
        Result r3 = dispatcher.completeTask(task);
        System.out.println("   OK: " + r3.ok() + ", reason: " + r3.reason());

        System.out.println("\n5. Финальные статусы:");
        System.out.println("   Drone: " + heavyDrone.getStatus());
        System.out.println("   Task: " + task.getState());
    }
}
