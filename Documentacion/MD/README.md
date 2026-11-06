# CalculadoraFinanciera 
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

**CalculadoraFinanciera** es una biblioteca ligera y de alto rendimiento en Java diseñada para facilitar cálculos financieros, utilizando `BigDecimal` de manera nativa para evitar problemas de precisión en operaciones monetarias.

---

## Características principales
- Cálculo de interés simple y compuesto.
- Generación de tablas de amortización de préstamos (Sistema Francés).
- Evaluación de proyectos mediante Valor Actual Neto (VAN) y Tasa Interna de Retorno (TIR).
- Conversión avanzada de tasas de interés (nominal, efectiva, anual/mensual).
- Precisión absoluta con `BigDecimal` en todos los cálculos monetarios.

---

## Instalación

Puedes integrar **CalculadoraFinanceira** en tu proyecto utilizando diversos gestores de dependencia.

### Maven (`pom.xml`)
```xml
<dependency>
    <groupId>com.github.boniatoBank</groupId>
    <artifactId>calculadora-financiera</artifactId>
    <version>1.0.0</version>
</dependency>