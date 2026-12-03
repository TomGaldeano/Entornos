package Patata;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void ejecutarComparacion(int numPedidos, int numClientes, int numVip, double impuesto) {
        Random rnd = new Random(42); // fixed seed -> reproducible data

        List<String> pedidos = new ArrayList<>(numPedidos);
        for (int i = 0; i < numPedidos; i++) {
            String idCliente = "CLI" + rnd.nextInt(numClientes);
            double importe = Math.round((5 + rnd.nextDouble() * 295) * 100.0) / 100.0;
            pedidos.add(idCliente + ";" + importe);
        }

        List<String> clientesVip = new ArrayList<>(numVip);
        for (int i = 0; i < numVip; i++) {
            clientesVip.add("CLI" + i);
        }

        SinOptimizar original = new SinOptimizar();
        ProcesadorFacturacion optimizado = new ProcesadorFacturacion();

        // Warm-up so the JIT doesn't skew the first measurement
        original.generarInforme(pedidos.subList(0, Math.min(500, numPedidos)), clientesVip, impuesto);
        optimizado.generarInforme(pedidos.subList(0, Math.min(500, numPedidos)), clientesVip, impuesto);

        long t0 = System.nanoTime();
        String informeOriginal = original.generarInforme(pedidos, clientesVip, impuesto);
        long t1 = System.nanoTime();
        String informeOptimizado = optimizado.generarInforme(pedidos, clientesVip, impuesto);
        long t2 = System.nanoTime();

        double msOriginal = (t1 - t0) / 1000000.0;
        double msOptimizado = (t2 - t1) / 1000000.0;

        System.out.printf("Orders: %d | Clients: %d | VIPs: %d | Tax: %.2f%n",
                numPedidos, numClientes, numVip, impuesto);
        System.out.printf("Original : %10.2f ms%n", msOriginal);
        System.out.printf("Optimized: %10.2f ms%n", msOptimizado);
        System.out.printf("Speedup  : %10.1fx%n", msOriginal / msOptimizado);
        System.out.println("Same output? " + informeOriginal.equals(informeOptimizado));
        System.out.println("Last line: " + informeOptimizado.substring(informeOptimizado.lastIndexOf("RESUMEN")));
        System.out.println();
    }

    public static void main(String[] args) {
        ejecutarComparacion(100000, 5000, 3000, 0.21);
    }
}