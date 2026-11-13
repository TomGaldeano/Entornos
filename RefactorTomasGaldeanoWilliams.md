## Ejercicio 7: Código Duplicado

### Código original:
```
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
```

Refactorízalo para eliminar la duplicación.
### Código refactorizado:
```
public void guardarPersona(Persona persona) {
    if (persona == null) {
        throw new IllegalArgumentException();
    }
    validarPersona(persona);
    repositorio.save(profesor);
    Class cls = persona.getClass();
    logger.info(""+cls.getName()+"guardado");
}
```
## Ejercicio 8: Método Largo

### Código original:
```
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
```
Refactorízalo en métodos pequeños.
### Código refactorizado:
```
public class procesarPedido {
    private Pedido pedido;
    private BigDecimal subtotal = BigDecimal.ZERO, descuento = BigDecimal.ZERO, BigDecimal = BigDecimal.ZERO, total = BigDecimal.ZERO;


    procesarPedido(Pedido pedido){
        this.pedido = pedido;
    }
    public boolean ValidarCliente(){
    boolean valido = true;
    if (pedido.getCliente() == null) {
        logger.error("Cliente nulo");
        valido = false;
    }

    // Validar dirección
    if (pedido.getDireccion() == null || pedido.getDireccion().isBlank()) {
        logger.error("Dirección vacía");
        valido = false;
    }
    return valido;
    }

    public void CalcularTotal(){
        // Calcular totales
        for (Item item : pedido.getItems()) {
            subtotal = subtotal.add(item.getPrecio().multiply(BigDecimal.valueOf(item.getCantidad())));
    }
    }

    public void CalcularDescuento(){
    // Aplicar descuento
    if (pedido.getCliente().tieneDescuento()) {
        descuento = subtotal.multiply(new BigDecimal("0.10"));
    }
    }

    public void CalcularIva(){
    // Calcular IVA
    iva = subtotal.subtract(descuento).multiply(new BigDecimal("0.21"));
    total = subtotal.subtract(descuento).add(iva);
    }

    
    public void GuardarPedido(){
        // Guardar pedido
        repositorio.guardar(pedido);
    }
    
    public void EnviarEmail(){
        // Enviar email
        emailService.enviar(pedido.getCliente().getEmail(), "Pedido procesado");
    }
}
```
## Ejercicio 9: Magic Numbers

### Código original:
```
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
```
Refactorízalo usando constantes y enums.
### Código refactorizado:

## Ejercicio 10: Nombres Pobres
```
public class Calculadora {
    private BigDecimal = new BigDecimal("0.21");
    private int mayoria_edad = 18;
    private Map<String, Integer> plazos = Map.of("normal", 30, "urgente", 2,"express",1);
    public BigDecimal calcularImpuesto(BigDecimal monto) {
        return monto.multiply(IVA);
    }

    public boolean esMayorDeEdad(int edad) {
        return edad >= mayoria_edad;
    }

    public int obtenerDiasPlazo(String tipo) {
        return switch (tipo) {
            case "normal" -> plazos.get("normal");
            case "urgente" -> plazos.get("urgente");
            case "express" -> plazos.get("express");
            default -> "normal";
        };
    }
}
```
### Código original:
```
public class C {
    public int p(int a, int b) {
        int x = a + b;
        int y = a - b;
        return x * y;
    }
}
```
Refactorízalo con nombres descriptivos.
### Código refactorizado:
```
public class Calculadora {
    public int productoDosFacotoresIgaulesDistintoSigno(int valor1, int valor2) {
        // (a+b)*(a-b)
        return valor1*valor1-valor2*valor2;
    }
}
```