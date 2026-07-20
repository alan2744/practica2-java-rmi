package mx.ipn.esimecu.rpc;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class ServidorRMI {
    public static void main(String[] args) throws Exception {
        LocateRegistry.createRegistry(1099);
        
        Calculadora servicioCalc = new CalculadoraImpl();
        BitacoraRemota servicioBitacora = new BitacoraImpl();

        Naming.rebind("rmi://localhost:1099/CalculadoraIPN", servicioCalc);
        Naming.rebind("rmi://localhost:1099/BitacoraIPN", servicioBitacora);

        System.out.println("Servidor RMI (Calculadora + Bitacora) listo en puerto 1099");
    }
}
