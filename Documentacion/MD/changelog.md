# Changelog

## v1.1 - 2026/11/06

### Agregado
- Se añadió soporte para autenticación de dos factores (2FA) mediante aplicaciones TOTP.
- Nuevo endpoint REST `/api/v1/users/export/<user_id>` para descargar los datos del usuario en formato CSV.
- Integración con pasarela de pagos para tarjetas de crédito y débito.

### Cambios
- Optimizado el rendimiento de las consultas SQL en el módulo de reportes, reduciendo el tiempo de respuesta en un 40%.
- Actualizada la interfaz del panel de control principal para mejorar la accesibilidad móvil y el diseño responsivo.


### Arreglado
- Corregido un overflow visual en las tablas de datos cuando los nombres de usuario superaban los 30 caracteres.

### Seguridad
- Actualizada la dependencia principal de Spring Security para mitigar una vulnerabilidad moderada (CVE-2026-XXXX).
- Implementada una política de limitación de intetos mas estricta en el endpoint de inicio de sesión para prevenir ataques de fuerza bruta.

---

## v1.0 - 2026/03/15

### Agregado (Added)
- Lanzamiento inicial de la aplicación.
- Módulo completo de gestión de usuarios (CRUD de perfiles, roles y permisos).
- Sistema de notificaciones por correo electrónico integrado.
- Documentación inicial de la API.