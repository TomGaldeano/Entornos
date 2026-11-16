# Ejercicios de Optimización

## Ejercicio 11: Switch vs Pattern Matching

### Código original:
```
public String getTipo(Usuario usuario) {
    return switch (usuario.getTipo()) {
        case 1 -> "Admin";
        case 2 -> "Gestor";
        case 3 -> "Usuario";
        case 4 -> "Invitado";
        default -> "Desconocido";
    };
}
```
### Optimízalo usando un enum con método o un switch más expresivo.
```
```
## Ejercicio 12: Bucles vs Streams

### Código original:
```
public List<Integer> getPares(List<Integer> numeros) {
    List<Integer> resultado = new ArrayList<>();
    for (int i = 0; i < numeros.size(); i++) {
        if (numeros.get(i) % 2 == 0) {
            resultado.add(numeros.get(i));
        }
    }
    return resultado;
}
```
### Optimízalo usando streams.
```
```
## Ejercicio 13: Map vs Switch

### Código original:
```
public int getPrecioEnvio(String pais) {
    return switch (pais.toLowerCase()) {
        case "españa" -> 5;
        case "francia" -> 8;
        case "alemania" -> 10;
        case "italia" -> 7;
        case "portugal" -> 4;
        case "reino unido" -> 12;
        case "belgica" -> 9;
        case "paises bajos" -> 11;
        default -> 15;
    };
}
```
### Optimízalo usando Map.
```
```
## Ejercicio 14: Null Checking

### Código original:
```
public String getNombre(Usuario usuario) {
    if (usuario == null) {
        return "Anónimo";
    }

    if (usuario.getNombre() == null) {
        return "Sin nombre";
    }

    return usuario.getNombre();
}
```
### Optimízalo usando Optional.
```

```
## Ejercicio 15: Construcción de cadenas

### Código original:
```
String mensaje = "El usuario " + usuario.getNombre() + " con ID " + usuario.getId()
        + " ha realizado " + pedido.getCantidad() + " compras por un total de " + pedido.getTotal() + " euros.";
```
### Optimízalo usando StringBuilder o String.format.
```

```