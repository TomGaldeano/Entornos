package Patata;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ProcesadorFacturacion {

    private static final double DESCUENTO_VIP = 0.15;
    private static final double UMBRAL_INFORME = 100;

    public String generarInforme(List<String> pedidos, List<String> clientesVip, double impuesto) {
        Set<String> vipSet = new HashSet<>(clientesVip);

        StringBuilder resultado = new StringBuilder();
        int contador = 0;
        double totalGlobal = 0;

        for (int i = 0; i < pedidos.size(); i++) {
            String[] datos = pedidos.get(i).split(";");
            String idCliente = datos[0];
            double importe = Double.parseDouble(datos[1]);

            double importeFinal = importe;
            if (vipSet.contains(idCliente)) {
                importeFinal = importe - (importe * DESCUENTO_VIP);
            }

            importeFinal = importeFinal + (importeFinal * impuesto);
            totalGlobal += importeFinal;

            if (importeFinal > UMBRAL_INFORME) {
                contador++;
                resultado.append("Pedido [").append(i)
                        .append("] Cliente: ").append(idCliente)
                        .append(" -> Total: ").append(importeFinal)
                        .append("\n");
            }
        }

        resultado.append("RESUMEN: ").append(contador)
                .append(" pedidos superiores a 100€. Total: ").append(totalGlobal);
        return resultado.toString();
    }
}