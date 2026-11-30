import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias de {@link GestorInventario}.
 * Cada prueba sigue AAA (Arrange, Act, Assert) y es independiente:
 * se crea un gestor nuevo antes de cada método.
 */
class GestorInventarioTest {

    private static final double DELTA = 0.0001;

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    @Test
    void calcularPrecioFinal_descuentosValidos_calculaPrecioCorrecto() {
        // Arrange
        double precioBase = 200.0;

        // Act
        double normalFrecuente = gestor.calcularPrecioFinal(precioBase, 10.0, true);
        double sinDescuento = gestor.calcularPrecioFinal(precioBase, 0.0, false);
        double descuentoTotal = gestor.calcularPrecioFinal(precioBase, 100.0, false);

        // Assert
        assertEquals(171.0, normalFrecuente, DELTA); // 200 - 10% = 180; 180 - 5% = 171
        assertEquals(200.0, sinDescuento, DELTA);
        assertEquals(0.0, descuentoTotal, DELTA);
    }

    @Test
    void calcularPrecioFinal_descuentoFueraDeRango_lanzaExcepcion() {
        // Arrange
        double precioBase = 100.0;
        double descuentoNegativo = -10.0;
        double descuentoMayorACien = 150.0;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioBase, descuentoNegativo, false));
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioBase, descuentoMayorACien, false));
    }

    @Test
    void hayStockSuficiente_casosLimite_evaluaCorrectamente() {
        // Arrange
        int stock = 5;

        // Act
        boolean stockExacto = gestor.hayStockSuficiente(stock, 5);
        boolean stockInsuficiente = gestor.hayStockSuficiente(stock, 6);
        boolean cantidadCero = gestor.hayStockSuficiente(stock, 0);

        // Assert
        assertTrue(stockExacto);
        assertFalse(stockInsuficiente);
        assertFalse(cantidadCero);
    }

    @Test
    void generarCodigoLote_datosLimite_validaCategoriaYNumero() {
        // Arrange
        String categoriaValida = "  ropa ";

        // Act
        String codigoValido = gestor.generarCodigoLote(categoriaValida, 15);
        String codigoCategoriaNula = gestor.generarCodigoLote(null, 1);
        String codigoCategoriaVacia = gestor.generarCodigoLote("   ", 1);

        // Assert
        assertEquals("ROPA-15", codigoValido);
        assertNull(codigoCategoriaNula);
        assertNull(codigoCategoriaVacia);
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote(categoriaValida, 0));
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote(categoriaValida, -3));
    }
}