package crudpoo;

import java.util.ArrayList;

public class CrudProductos extends CrudConsola<Producto> {

    private final ArrayList<Producto> productos;
    private final ArrayList<Categoria> categorias;   

    public CrudProductos(ArrayList<Producto> productos, ArrayList<Categoria> categorias) {
    this.productos = productos;
    this.categorias = categorias;
    }

    public void crear() {
        System.out.println("\n=== Menu Crear producto ===");
        System.out.println(" ");
        String nombre;  // Bucle para validar que el nombre no esté vacío.
        do {
        nombre = leerTexto("Nombre del producto: ");
        if (nombre.trim().isEmpty()) { // Comprueba si está vacío.
            System.out.println("El nombre no puede estar vacío. Por favor, inténtelo de nuevo.");
        }
        } while (nombre.trim().isEmpty());

        double peso = leerDouble("Peso: ");
        double precio = leerDouble("Precio: ");
        if (categorias.isEmpty()) {
            System.out.println("No hay categorías. Creá una primero.");
            return;
        }
            System.out.println("Categorías:");
            Categoria seleccionada = null;
            while (seleccionada == null) {
                for (Categoria c : categorias) {
                    System.out.println(c.getId() + ") " + c.getNombre());
                }
                int idCat = leerEntero("Elegí id de categoría: ");
                for (Categoria c : categorias) {
                    if (c.getId() == idCat) { 
                        seleccionada = c; 
                        break; 
                    }
                }
                if (seleccionada != null) {
                    productos.add(new Articulo(nombre, peso, precio, seleccionada));
                    System.out.println("Artículo creado.");
                } else {
                    System.out.println("Categoría inválida.");
                }

            }
    }

    @Override
    public void listar() {
        if (productos.isEmpty()) {
            System.out.println("(sin productos)");
        } else {
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("Id del producto: ");
        for (Producto p : productos) {
            if (p.getId() == id) {
                
            String nuevoNombre = "";
            while (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            nuevoNombre = leerTexto("Nuevo nombre: ");
            if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacío. Por favor, ingrese un nombre.");
                }
            }
                
            double nuevoPeso = leerDouble("Nuevo peso: ");
            double nuevoPrecio = leerDouble("Nuevo precio: ");
                p.setNombre(nuevoNombre);
                p.setPeso(nuevoPeso);
                p.setPrecio(nuevoPrecio);
               
                if (p instanceof Articulo) {
                    System.out.println("¿Cambiar categoría? 1 = Sí / 0 = No");
                    int cam = leerEntero("Opción: ");
                    if (cam == 1) {
                        for (Categoria c : categorias) {
                            System.out.println(c.getId() + ") " + c.getNombre());
                        }
                        int idCat = leerEntero("Elegí id de categoría: ");
                        for (Categoria c : categorias) {
                            if (c.getId() == idCat) { ((Articulo)p).setCategoria(c); break; }
                        }
                    }
                }
            System.out.println("Actualizado: " + p);
                return;
            }
        }
        System.out.println("No se encontró producto con id " + id);
    }
    
    @Override
    public void eliminar() {
        int id = leerEntero("Id del producto a eliminar: ");
        boolean eliminado = productos.removeIf(p -> p.getId() == id);
        System.out.println(eliminado ? "Producto eliminado." : "No existía ese id.");
    }
}