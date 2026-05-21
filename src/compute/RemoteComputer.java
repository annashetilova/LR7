package compute;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RemoteComputer extends Remote {
    <T> T executeTask(ComputeTask<T> task) throws RemoteException;
}