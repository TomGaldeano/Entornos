# Changelog

Todas las modificaciones notables de este proyecto serán documentadas en este archivo.

El formato está basado en [Keep a Changelog](https://keepachangelog.com/es-ES/1.1.0/),
y este proyecto adhiere al [Versionado Semántico](https://semver.org/lang/es/).

## [1.1.0] - 2026-11-06

### Agregado (Added)
- Se añadió soporte para autenticación de dos factores (2FA) mediante aplicaciones TOTP.
- Nuevo endpoint REST `/api/v1/users/export` para descargar los datos del usuario en formato CSV.
- Integración con pasarela de pagos internacional para tarjetas de crédito y débito.

### Cambiado (Changed)
- Se optimizó el rendimiento de las consultas SQL en el módulo de reportes, reduciendo el tiempo de respuesta en un 40%.
- Actualizada la interfaz del panel de control principal para mejorar la accesibilidad móvil y el diseño responsivo.

### Deprecado (Deprecated)
- El método de autenticación por API Key en la cabecera de las peticiones queda obsoleto; será eliminado en la versión `2.0.0`. Utilice tokens Bearer (JWT) en su lugar.

### Arreglado (Fixed)
- Solucionado un error crítico que impedía el cierre de sesión automático tras la expiración del token JWT.
- Corregido un desbordamiento visual en las tablas de datos cuando los nombres de usuario superaban los 30 caracteres.

### Seguridad (Security)
- Actualizada la dependencia principal de Spring Security para mitigar una vulnerabilidad moderada (CVE-2026-XXXX).
- Implementada una política de limitación de tasa más estricta en el endpoint de inicio de sesión para prevenir ataques de fuerza bruta.

---

## [1.0.0] - 2026-03-15

### Agregado (Added)
- Lanzamiento inicial de la aplicación.
- Módulo completo de gestión de usuarios (CRUD de perfiles, roles y permisos).
- Sistema de notificaciones por correo electrónico integrado con SendGrid.
- Documentación inicial de la API con Swagger/OpenAPI.