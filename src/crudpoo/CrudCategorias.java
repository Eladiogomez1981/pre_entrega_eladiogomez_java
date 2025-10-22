package crudpoo;

import java.util.ArrayList;

public class CrudCategorias extends CrudConsola<Categoria> {

    private final ArrayList<Categoria> categorias;

    public CrudCategorias(ArrayList<Categoria> categorias) {
        this.categorias = categorias;
    }

    @Override
    public void crear() {
        String nombre = ""; 
        while (nombre.trim().isEmpty()) {
        nombre = leerTexto("Nombre de la nueva categoría: ");
        if (nombre.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacío. Inténtelo de nuevo.");
        }
    }
    categorias.add(new Categoria(nombre));
    System.out.println("Categoría creada.");
    }

    @Override
    public void listar() {
        if (categorias.isEmpty()) {
            System.out.println("(sin categorías)");
        } else {
            for (Categoria c : categorias) {
                System.out.println(c);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("Id de la categoría: ");
    for (Categoria c : categorias) {
        if (c.getId() == id) {
            String nuevo;
            do {
                nuevo = leerTexto("Nuevo nombre: ");
                if (nuevo == null || nuevo.trim().isEmpty()) {
                    System.out.println("El nombre no puede estar vacío. Inténtelo de nuevo.");
                }
            } while (nuevo == null || nuevo.trim().isEmpty());
            
            c.setNombre(nuevo);
            System.out.println("Actualizada: " + c);
            return;
        }
    }
    System.out.println("No se encontró categoría con id " + id);
}

    @Override
    public void eliminar() {
        int id = leerEntero("Id de la categoría a eliminar: ");
        boolean eliminado = categorias.removeIf(c -> c.getId() == id);
        System.out.println(eliminado ? "Categoría eliminada." : "No existía ese id.");
    }
}