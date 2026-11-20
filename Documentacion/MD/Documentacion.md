# API Reference - Gestión de productos

## Obtener un producto por ID

Permite recuperar la información detallada de un producto específico a partir de su identificador único dentro del sistema.

* **URL:** `/api/v1/users/{id}`
* **Método HTTP:** `GET`
* **Requiere Autenticación:** Sí (Bearer Token)

---

## Parámetros

### Parámetros de Ruta (Path Parameters)

| Nombre | Tipo | Requerido | Descripción |
| :--- | :--- | :--- | :--- |
| `id` | `Long` / `String` | **Sí** | Identificador único del producto (ej. ID de base de datos o UUID). |

### Parámetros de Consulta (Query Parameters)

| Nombre | Tipo | Requerido | Descripción |
| :--- | :--- | :--- | :--- |
| `includeDetails` | `Boolean` | No | Si se establece en `true`, incluye información extendida (historial de producto, stock y variaciones de precio). Por defecto es `false`. |

---

## Códigos de Respuesta

| Código | Estado | Descripción |
| :---: | :--- | :--- |
| **200** | `OK` | El producto fue encontrado y los datos se devolvieron correctamente. |
| **400** | `Bad Request` | El formato del ID proporcionado es inválido o faltan parámetros requeridos. |
| **404** | `Not Found` | No existe ningún producto registrado con el ID especificado. |
| **500** | `Internal Server Error` | Ocurrió un error inesperado en el servidor al procesar la solicitud. |

---

## Ejemplo de Solicitud y Respuesta

### 1. Solicitud (Request)

* **Método:** `GET`
* **URL:** `https://api.boniato.com/api/v1/patatas/45892?includeDetails=true`
* **Cabeceras (Headers):**
  ```http
  Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVC...
  Accept: application/json