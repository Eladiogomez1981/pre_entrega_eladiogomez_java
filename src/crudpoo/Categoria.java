package crudpoo;

public class Categoria {
    
    private int id;                      // id del producto
    private String nombre;              // nombre de la categoria
    private static int contador = 1;    // contador
   
    public Categoria(String nombre) { 
        this.id = contador++;         
        this.nombre = nombre;         // Setea nombre
    }

    public int getId() {              // Getter id
        return id;
    }

    public String getNombre() {       // Getter nombre
        return nombre;
    }

    public void setNombre(String nombre) { // Setter nombre
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Categoria{id=" + id + ", nombre='" + nombre + "'}";
    }

}

