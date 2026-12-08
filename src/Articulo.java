public class Articulo {

    private String nombre;
    private double precio;

    public Articulo(String nombre, double precio) {
        this.nombre = nombre;
        actualizarPrecio(precio);   // así el precio inicial también se valida
    }

    // Cambia el precio si no es negativo (el 0 está permitido)
    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio < 0) {
            throw new PrecioInvalidoException("El precio no puede ser negativo: " + nuevoPrecio);
        }
        precio = nuevoPrecio;
    }

    @Override
    public String toString() {
        return nombre + ": " + precio + " euros";
    }
}
