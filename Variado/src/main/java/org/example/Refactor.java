package org.example;

public class Refactor {
    public void guardarEstudiante(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException();
        }
        validarEstudiante(estudiante);
        repositorio.save(estudiante);
        logger.info("Estudiante guardado");
    }

    public void guardarProfesor(Profesor profesor) {
        if (profesor == null) {
            throw new IllegalArgumentException();
        }
        validarProfesor(profesor);
        repositorio.save(profesor);
        logger.info("Profesor guardado");
    }

    public void procesarPedido(Pedido pedido) {
        // Validar cliente
        if (pedido.getCliente() == null) {
            logger.error("Cliente nulo");
            return;
        }

        // Validar dirección
        if (pedido.getDireccion() == null || pedido.getDireccion().isBlank()) {
            logger.error("Dirección vacía");
            return;
        }

        // Calcular totales
        BigDecimal subtotal = BigDecimal.ZERO;
        for (Item item : pedido.getItems()) {
            subtotal = subtotal.add(item.getPrecio().multiply(BigDecimal.valueOf(item.getCantidad())));
        }

        // Aplicar descuento
        BigDecimal descuento = BigDecimal.ZERO;
        if (pedido.getCliente().tieneDescuento()) {
            descuento = subtotal.multiply(new BigDecimal("0.10"));
        }

        // Calcular IVA
        BigDecimal iva = subtotal.subtract(descuento).multiply(new BigDecimal("0.21"));
        BigDecimal total = subtotal.subtract(descuento).add(iva);

        // Guardar pedido
        repositorio.guardar(pedido);

        // Enviar email
        emailService.enviar(pedido.getCliente().getEmail(), "Pedido procesado");
    }

    public class Calculadora {
        public BigDecimal calcularImpuesto(BigDecimal monto) {
            return monto.multiply(new BigDecimal("0.21"));
        }

        public boolean esMayorDeEdad(int edad) {
            return edad >= 18;
        }

        public int obtenerDiasPlazo(String tipo) {
            return switch (tipo) {
                case "normal" -> 30;
                case "urgente" -> 7;
                case "express" -> 1;
                default -> 30;
            };
        }
    }

    public class C {
        public int p(int a, int b) {
            int x = a + b;
            int y = a - b;
            return x * y;
        }
    }

}
