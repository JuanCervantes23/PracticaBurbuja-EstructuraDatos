# Ordenamiento Burbuja Normal vs. Burbuja Mejorado (Java)

Práctica de **Estructura de Datos** enfocada en implementar, comparar y analizar el rendimiento entre el algoritmo tradicional de **Ordenamiento Burbuja** y su versión **Optimizada (Burbuja Mejorado)** en Java.

**Autor:** Juan Francisco Otero Cervantes

---

## 🎯 Objetivos
- Comprender la lógica de comparación e intercambio de elementos adyacentes en el algoritmo de ordenamiento por burbuja.
- Implementar una variable bandera (`boolean huboIntercambio`) para detener la ejecución anticipadamente cuando el arreglo ya se encuentra ordenado.
- Evidenciar mediante métricas (`pasadas`, `comparaciones` e `intercambios`) la diferencia de rendimiento entre ambos enfoques.

---

## ⚙️ Descripción de los Algoritmos

| Característica | `ordenamientoBurbuja` (Normal) | `ordenamientoBurbujaMejorado` (Optimizado) |
| :--- | :--- | :--- |
| **Límite ciclo externo** | `i < n - 1` | `i < n - 1` (con salida anticipada vía `break`) |
| **Límite ciclo interno** | `j < n - 1` | `j < n - 1 - i` (ignora elementos ya ordenados al final) |
| **Control de estado** | Ninguno (siempre ejecuta todas las pasadas) | Bandera `huboIntercambio` para detectar orden completo |
| **Mejor caso (ya ordenado)** | $O(n^2)$ | $O(n)$ |
| **Peor caso (invertido)** | $O(n^2)$ | $O(n^2)$ |

---

## 📂 Estructura del Proyecto

```text
parcial_2/
├── src/
│   └── parcial_2/
│       └── OrdenamientoBurbuja.java   # Implementación de ambos métodos y pruebas en main
└── README.md                          # Documentación de la práctica
```

---

## ▶️ Ejecución y Resultados en Consola

1. Abre el proyecto **`parcial_2`** en **Apache NetBeans** (JDK 8 o superior).
2. Ejecuta el archivo `OrdenamientoBurbuja.java` con **`Shift + F6`**.

### Salida obtenida
```text
=== Prueba 1: Arreglo desordenado ===
Arreglo inicial:  [64, 34, 25, 12, 22, 11, 90, 5]
Burbuja normal:   [5, 11, 12, 22, 25, 34, 64, 90] -> Pasadas: 7 | Comparaciones: 49 | Intercambios: 21
Burbuja mejorado: [5, 11, 12, 22, 25, 34, 64, 90] -> Pasadas: 7 | Comparaciones: 28 | Intercambios: 21

=== Prueba 2: Arreglo parcialmente ordenado ===
Arreglo inicial:  [1, 2, 3, 4, 5, 6, 8, 7]
Burbuja normal:   [1, 2, 3, 4, 5, 6, 7, 8] -> Pasadas: 7 | Comparaciones: 49 | Intercambios: 1
Burbuja mejorado: [1, 2, 3, 4, 5, 6, 7, 8] -> Pasadas: 2 | Comparaciones: 13 | Intercambios: 1

=== Prueba 3: Arreglo ya ordenado ===
Arreglo inicial:  [1, 2, 3, 4, 5, 6, 7, 8]
Burbuja normal:   [1, 2, 3, 4, 5, 6, 7, 8] -> Pasadas: 7 | Comparaciones: 49 | Intercambios: 0
Burbuja mejorado: [1, 2, 3, 4, 5, 6, 7, 8] -> Pasadas: 1 | Comparaciones: 7 | Intercambios: 0
```
