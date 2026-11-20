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
public enum TipoUsuario {
    ADMIN("Admin"),
    GESTOR("Gestor"),
    USUARIO("Usuario"),
    INVITADO("Invitado"),
    DESCONOCIDO("Desconocido");

    private final String etiqueta;

    TipoUsuario(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
public String getTipo(Usuario usuario) {
    return (usuario != null && usuario.getTipo() != null)
        ? usuario.getTipo().getEtiqueta()
        : TipoUsuario.DESCONOCIDO.getEtiqueta();
}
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
public List<Integer> getPares(List<Integer> numeros) {
    if (numeros == null) {
        return List.of();
    }
    return numeros.stream()
        .filter(n -> n != null && n % 2 == 0)
        .toList();
}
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
import java.util.Map;

private static final Map<String, Integer> PRECIOS_ENVIO = Map.of(
    "españa", 5,
    "francia", 8,
    "alemania", 10,
    "italia", 7,
    "portugal", 4,
    "reino unido", 12,
    "belgica", 9,
    "paises bajos", 11,
    "default", 15
);

public int getPrecioEnvio(String pais) {
    if (pais == null) {
        return PRECIOS_ENVIO.get("default")
    }
    return PRECIOS_ENVIO.getOrDefault(pais.toLowerCase(), PRECIO_ENVIO.get("default"));
}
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
public String getNombre(Usuario usuario) {
    return Optional.ofNullable(usuario)
        .map(u -> Optional.ofNullable(u.getNombre()).orElse("Sin nombre"))
        .orElse("Anónimo");
}
```
## Ejercicio 15: Construcción de cadenas

### Código original:
```
String mensaje = "El usuario " + usuario.getNombre() + " con ID " + usuario.getId()
        + " ha realizado " + pedido.getCantidad() + " compras por un total de " + pedido.getTotal() + " euros.";
```
### Optimízalo usando StringBuilder o String.format.
```
StringBuilder sb = new StringBuilder();
sb.append("El usuario ")
  .append(usuario.getNombre())
  .append(" con ID ")
  .append(usuario.getId())
  .append(" ha realizado ")
  .append(pedido.getCantidad())
  .append(" compras por un total de ")
  .append(pedido.getTotal())
  .append(" euros.");

String mensaje = sb.toString();
```