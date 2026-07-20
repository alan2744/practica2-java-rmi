# Práctica 2: Java RMI — Invocación Remota de Métodos (ESIME Culhuacán)

Este repositorio contiene la implementación de un servicio distribuido RMI empleando Java JDK.

## Contenido
- `src/mx/ipn/esimecu/rpc/Calculadora.java`: Interfaz remota de operaciones aritméticas.
- `src/mx/ipn/esimecu/rpc/CalculadoraImpl.java`: Implementación del servicio de calculadora.
- `src/mx/ipn/esimecu/rpc/BitacoraRemota.java`: Interfaz remota del servicio de bitácora.
- `src/mx/ipn/esimecu/rpc/BitacoraImpl.java`: Implementación de la bitácora de operaciones.
- `src/mx/ipn/esimecu/rpc/ServidorRMI.java`: Publicación y registro de servicios en `rmiregistry`.
- `src/mx/ipn/esimecu/rpc/ClienteRMI.java`: Cliente para invocación de procedimientos remotos.

## Compilación y Ejecución
```bash
cd src
javac mx/ipn/esimecu/rpc/*.java
java -Djava.rmi.server.hostname=127.0.0.1 mx.ipn.esimecu.rpc.ServidorRMI
java mx.ipn.esimecu.rpc.ClienteRMI 127.0.0.1
