// Clase de prueba
public class MainArticulo {
    public static void main(String[] args) {
        Articulo articulo = new Articulo("Ratón", 15);

        // Sin try-catch ni throws: el compilador no obliga
        articulo.actualizarPrecio(20);
        System.out.println(articulo);

        articulo.actualizarPrecio(0);
        System.out.println(articulo);

        // Precio negativo: capturamos la excepción
        try {
            articulo.actualizarPrecio(-5);
        } catch (PrecioInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        /*
         ¿Por qué PrecioInvalidoException hereda de RuntimeException?
         Para que sea no comprobada y no obligue a usar try-catch cada vez.

         ¿Qué diferencia hay con OperacionNoValidaException?
         Aquella es comprobada (el compilador obliga a tratarla) y esta no.

         ¿Cuándo conviene una comprobada en lugar de una no comprobada?
         Cuando el error es previsible y quien llama al método puede reaccionar,
         por ejemplo un fichero o una configuración incorrecta.
         La no comprobada es mejor para errores de programación o datos mal pasados.

         ¿Por qué validar dentro de actualizarPrecio() y no solo en la clase de prueba?
         Porque así el objeto nunca queda con un precio inválido, lo use quien lo use,
         y no hay que repetir la comprobación.
         */
    }
}
