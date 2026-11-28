# Conversor de Monedas

Aplicación de consola en **Java** que convierte entre divisas con tasas **en tiempo real** de la API [ExchangeRate-API](https://www.exchangerate-api.com). Sirve para saber, antes de un pago internacional o un cambio de divisas, si la tasa que te ofrecen es justa.

**Tecnologías:** Java 17+ · `java.net.http.HttpClient` · Gson · ExchangeRate-API

## Estructura

| Paquete | Responsabilidad |
|---|---|
| `api` | Conexión HTTP con ExchangeRate-API |
| `servicios` | Lógica de conversión |
| `modelos` | Modelo `Moneda` |
| `menu` | Menú interactivo de consola |
| `util` | Validación de entradas, lectura de JSON (Gson) e impresión de resultados |

## Cómo ejecutarlo

1. Consigue una clave gratuita en https://www.exchangerate-api.com.
2. Guárdala en una variable de entorno:
   - Linux/macOS: `export EXCHANGE_RATE_API_KEY=tu_clave`
   - Windows (PowerShell): `$env:EXCHANGE_RATE_API_KEY="tu_clave"`
3. Abre el proyecto en IntelliJ IDEA (con Gson en el classpath) y ejecuta `Principal`.

Proyecto del programa **Oracle Next Education (ONE)**.

**Autor:** Diego Marciano · [GitHub](https://github.com/Diegomarcha20)
