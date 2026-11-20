package Patata.Boniato;

import java.util.List;

public class ProcesadorFacturacion {

    public String generarInforme(List<String> pedidos, List<String> clientesVip, double impuesto) {
        StringBuilder sb = new StringBuilder();
        int contador = 0;
        double totalGlobal = 0;

        for (int i = 0; i < pedidos.size(); i++) {
            String[] datos = pedidos.get(i).split(";");
            String idCliente = datos[0];
            double importe = Double.parseDouble(datos[1]);

            // Cálculo de descuento si es VIP
            boolean esVip = false;
            for (String s : clientesVip) {
                if (s.equals(idCliente)) {
                    esVip = true;
                    break;
                }
            }

            double importeFinal = importe;
            if (esVip) {
                importeFinal = importe - (importe * 0.15);
            }

            importeFinal = importeFinal + (importeFinal * impuesto);
            totalGlobal = totalGlobal + importeFinal;

            if (importeFinal > 100) {
                contador++;
                sb.append("Pedido [");
                sb.append(i);
                sb.append("] Cliente: ");sb.append(idCliente);
                sb.append(" -> Total: ");
                sb.append(importeFinal);
                sb.append("\n");
            }
        }

        sb.append("RESUMEN: ");
        sb.append(contador);
        sb.append(" pedidos superiores a 100€. Total: ");
        sb.append(totalGlobal);
        return sb.toString();
    }
}