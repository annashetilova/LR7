package client;

import compute.RemoteComputer;
import java.math.BigDecimal;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientApp {
    @SuppressWarnings("removal")
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Використання: java client.ClientApp <адреса_сервера> <точність>");
            System.exit(1);
        }

        //if (System.getSecurityManager() == null) {
        //    System.setSecurityManager(new SecurityManager());
        //}

        try {
            String serverAddress = args[0];
            int precision = Integer.parseInt(args[1]);

            // Знаходимо реєстр та віддалений об'єкт
            Registry registry = LocateRegistry.getRegistry(serverAddress);
            RemoteComputer computer = (RemoteComputer) registry.lookup("MathComputerNode");

            System.out.println("Відправляємо завдання на обчислення числа Pi...");
            PiTask piTask = new PiTask(precision);
            BigDecimal piResult = computer.executeTask(piTask);
            System.out.println("Результат Pi:\n" + piResult);

            System.out.println("\nВідправляємо завдання на обчислення експоненти (e)...");
            EulerTask eTask = new EulerTask(precision);
            BigDecimal eResult = computer.executeTask(eTask);
            System.out.println("Результат e:\n" + eResult);

        } catch (Exception e) {
            System.err.println("Помилка на стороні клієнта:");
            e.printStackTrace();
        }
    }
}