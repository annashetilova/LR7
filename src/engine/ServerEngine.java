package engine;

import compute.ComputeTask;
import compute.RemoteComputer;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class ServerEngine implements RemoteComputer {

    public ServerEngine() {
        super();
    }

    @Override
    public <T> T executeTask(ComputeTask<T> task) throws RemoteException {
        System.out.println(">>> Отримано нове обчислювальне завдання від клієнта.");
        // Коли об'єкт завдання надходить на сервер, у стані After Deserialization
        // він повністю готовий до виконання через поліморфний виклик calculate().
        long startTime = System.currentTimeMillis();
        T result = task.calculate();
        long endTime = System.currentTimeMillis();
        System.out.println(">>> Завдання виконано за " + (endTime - startTime) + " мс.");

        return result;
    }

    @SuppressWarnings("removal")
    public static void main(String[] args) {
//        if (System.getSecurityManager() == null) {
//           System.setSecurityManager(new SecurityManager());
//        }

        try {
            RemoteComputer engine = new ServerEngine();
            RemoteComputer stub = (RemoteComputer) UnicastRemoteObject.exportObject(engine, 0);

            LocateRegistry.createRegistry(1099);
            Registry registry = LocateRegistry.getRegistry();
            registry.rebind("MathComputerNode", stub); // Унікальне ім'я для реєстру

            System.out.println("Сервер обчислень (RMI) успішно запущено та очікує на завдання...");
        } catch (RemoteException e) {
            System.err.println("Помилка при запуску сервера:");
            e.printStackTrace();
        }
    }
}