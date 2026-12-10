public class GestorInventario {

    private String nombreArticulo;
    private double precioUnitario;
    private int cantidadStock;

    public GestorInventario() {
    }

    public GestorInventario(String nombreArticulo, double precioUnitario, int cantidadStock) {
        setNombreArticulo(nombreArticulo);
        setPrecioUnitario(precioUnitario);
        setCantidadStock(cantidadStock);
    }

    public String getNombreArticulo() {
        return nombreArticulo;
    }

    public void setNombreArticulo(String nombreArticulo) {
        if (nombreArticulo == null || nombreArticulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del artículo no puede estar vacío.");
        }
        this.nombreArticulo = nombreArticulo;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        if (precioUnitario < 0) {
            throw new IllegalArgumentException("El precio unitario no puede ser negativo.");
        }
        this.precioUnitario = precioUnitario;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        if (cantidadStock < 0) {
            throw new IllegalArgumentException("La cantidad en stock no puede ser negativa.");
        }
        this.cantidadStock = cantidadStock;
    }

    public void actualizarArticulo(String nombreArticulo, double precioUnitario, int nuevaCantidad) {
        setNombreArticulo(nombreArticulo);
        setPrecioUnitario(precioUnitario);
        setCantidadStock(nuevaCantidad);
    }

    public double calcularTotalConDescuento(double porcentajeDescuento) {
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100.");
        }
        double subtotal = this.cantidadStock * this.precioUnitario;
        double montoDescuento = subtotal * (porcentajeDescuento / 100.0);
        return subtotal - montoDescuento;
    }

    // Solo formatea y muestra: recibe el total ya calculado
    public void mostrarDetalleInventario(double totalValorizado) {
        System.out.println("Artículo: " + this.nombreArticulo + " | Stock: " + this.cantidadStock);
        System.out.println("Total inventario valorizado: $" + totalValorizado);
    }

    public static void main(String[] args) {
        GestorInventario item = new GestorInventario();
        item.actualizarArticulo("Laptop Pro", 12500.0, 8);
        
        double totalFinal = item.calcularTotalConDescuento(10.0);
        item.mostrarDetalleInventario(totalFinal);
    }
}