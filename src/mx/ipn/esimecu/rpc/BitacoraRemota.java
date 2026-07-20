package mx.ipn.esimecu.rpc;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface BitacoraRemota extends Remote {
    void registrar(String operacion) throws RemoteException;
    List<String> obtenerHistorial() throws RemoteException;
}
