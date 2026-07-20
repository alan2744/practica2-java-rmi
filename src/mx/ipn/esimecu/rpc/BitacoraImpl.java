package mx.ipn.esimecu.rpc;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class BitacoraImpl extends UnicastRemoteObject implements BitacoraRemota {
    private static final long serialVersionUID = 1L;
    private final List<String> historial;

    public BitacoraImpl() throws RemoteException {
        super();
        this.historial = new ArrayList<>();
    }

    @Override
    public synchronized void registrar(String operacion) throws RemoteException {
        historial.add(operacion);
    }

    @Override
    public synchronized List<String> obtenerHistorial() throws RemoteException {
        return new ArrayList<>(historial);
    }
}
