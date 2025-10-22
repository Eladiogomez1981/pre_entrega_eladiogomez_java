package crudpoo;

public class Producto {

    private int id;              // Identidad única
    private String nombre;       // Nombre legible
    private double peso;         // peso en gramos del producto
    private double precio;       // Precio
    

    private static int contador = 1; // Contador

    public Producto(String nombre, double peso, double precio) { // Constructor
        this.id = contador++;       // Asignación de id autoincremental
        this.nombre = nombre;       // Guarda el nombre
        this.peso = peso;           // Guarda el peso
        this.precio = precio;       // Guarda el precio        
    }

    public int getId() {            // Getter id
        return id;
    }

    public String getNombre() {     // Getter nombre
        return nombre;
    }

    public void setNombre(String nombre) { // Setter nombre
        this.nombre = nombre;
    }

    public double getPeso() {     // Getter peso
        return peso;
    }

    public void setPeso(double peso) { // Setter peso
        this.peso = peso;
    }

    public double getPrecio() {     // Getter precio
        return precio;
    }

    public void setPrecio(double precio) { // Setter precio
        this.precio = precio;
    }

    @Override
    public String toString() {      // Representación legible
        return "Producto{id=" + id + ", nombre='" + nombre + "', peso='" + peso + "', precio=" + precio + "}";
    }

    
}