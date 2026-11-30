# Gestor de Inventario — ADA 5

Construcción de Software · Facultad de Matemáticas, UADY
Autor: José Ontiveros

Módulo heredado `GestorInventario` con pruebas unitarias (JUnit 5), defectos corregidos y documentación Javadoc.

## Estructura

```
src/main/java/GestorInventario.java      Código corregido y documentado
src/test/java/GestorInventarioTest.java  Pruebas unitarias JUnit 5
docs/                                    Javadoc en HTML (abrir docs/index.html)
pom.xml                                  Proyecto Maven
```

## Cómo ejecutar

```bash
mvn test                                   # corre las 17 pruebas
javadoc -d docs -author -version -encoding UTF-8 -charset UTF-8 src/main/java/GestorInventario.java
```

## Cambios de la versión 1.1.0

### Defectos corregidos

| Método | Defecto | Corrección |
|---|---|---|
| `calcularPrecioFinal` | Aceptaba descuentos negativos o mayores a 100%. Con -10% subía el precio; con 150% daba precio negativo. | Lanza `IllegalArgumentException` si el descuento está fuera de 0–100. |
| `hayStockSuficiente` | Usaba `>` en vez de `>=`. Con stock 5 y pedido de 5 regresaba `false`. | Cambiado a `>=`. |
| `generarCodigoLote` | Aceptaba número de lote 0 o negativo (generaba `ROPA-0`, `ROPA--3`). | Lanza `IllegalArgumentException` si el número es ≤ 0. |

### Pruebas agregadas

`GestorInventarioTest` con 17 pruebas en formato AAA, sin `if` ni ciclos:

- Casos normales: descuento común, cliente frecuente, stock mayor, código válido.
- Casos límite: descuento 0% y 100%, descuento negativo y mayor a 100, precio negativo, stock exacto, cantidad 0, stock negativo, categoría nula y vacía, lote 0 y negativo.
- Aserciones: `assertEquals`, `assertTrue`, `assertFalse`, `assertNull`, `assertThrows`.

### Documentación

- Javadoc de la clase y de cada método público con `@author`, `@version`, `@param`, `@return` y `@throws`.
- HTML generado en `docs/`.
- Constante `DESCUENTO_CLIENTE_FRECUENTE` en lugar del número mágico `0.05`.
