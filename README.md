# 💱 Conversor de Monedas Java - Challenge Alura

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![JSON](https://img.shields.io/badge/JSON-000000?style=for-the-badge&logo=json&logoColor=white)

Esta es una aplicación de consola desarrollada en **Java** que permite realizar conversiones de divisas en tiempo real utilizando la API de [ExchangeRate-API](https://www.exchangerate-api.com/).



## 🚀 Características

* **Conversión en Tiempo Real:** Obtiene las tasas de cambio más actuales directamente de la API.
* **Buscador Inteligente:** No necesitas saber el código ISO; puedes buscar por nombre de país o moneda (ej: "Peso", "Dolar", "Mexico").
* **Historial de Sesión:** Muestra un resumen de todas las conversiones realizadas con fecha y hora antes de salir.
* **Validación de Datos:** Manejo de errores para entradas no numéricas o códigos de moneda inexistentes.
* **Soporte Universal:** Acceso a más de 160 monedas globales.

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java 17+
* **Librería de JSON:** [Gson 2.10.1](https://github.com/google/gson)
* **Protocolo:** HTTP/Client (Java Native)
* **API:** ExchangeRate-API

## 📋 Requisitos

1.  Java JDK 17 o superior.
2.  Librería Gson añadida a las dependencias del proyecto.
3.  Una API Key de [ExchangeRate-API](https://www.exchangerate-api.com/).

## 📖 Uso de la Aplicación

Al iniciar, verás un menú interactivo:
1.  **Opción 1:** Ingresa el código origen (ej. USD), el destino (ej. MXN) y el monto.
2.  **Opción 2:** Escribe una palabra clave para encontrar el código de una moneda que no conozcas.
3.  **Opción 3:** Despliega la lista completa de todas las divisas soportadas.
4.  **Opción 4:** Finaliza el programa y muestra tu historial de conversiones.

---
Desarrollado como parte del Challenge de **Alura Latam** y **Oracle Next Education**.
