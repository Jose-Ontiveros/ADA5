/**
 * Clase que maneja operaciones básicas del inventario:
 * calcular precios, revisar stock y generar códigos de lote.
 *
 * @author José Ontiveros
 * @version 1.1
 */
public class GestorInventario {

    /**
     * Crea un nuevo gestor de inventario.
     */
    public GestorInventario() {
    }

    /**
     * Calcula el precio final de un producto aplicando el descuento.
     * Si el cliente es frecuente, se le quita un 5% extra al total
     * que ya tiene el descuento aplicado.
     *
     * @param precioBase precio original del producto
     * @param porcentajeDescuento descuento a aplicar, de 0 a 100
     * @param esClienteFrecuente true si el cliente es frecuente
     * @return el precio final a pagar
     * @throws IllegalArgumentException si el precio es negativo o el descuento no está entre 0 y 100
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Revisa si hay suficiente stock para un pedido.
     * Si el stock es igual a lo que se pide, sí alcanza.
     *
     * @param stockActual cantidad disponible en el almacén
     * @param cantidadSolicitada cantidad que se quiere sacar
     * @return true si alcanza el stock, false si no alcanza o si los datos no son válidos
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera el código de un lote con el formato CATEGORIA-NUMERO, por ejemplo "ROPA-15".
     * La categoría se pasa a mayúsculas y se le quitan los espacios.
     *
     * @param categoria categoría del producto
     * @param numero número del lote, debe ser mayor que 0
     * @return el código del lote, o null si la categoría está vacía o es null
     * @throws IllegalArgumentException si el número de lote es 0 o negativo
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor que cero");
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}