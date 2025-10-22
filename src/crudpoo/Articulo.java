package crudpoo;

public class Articulo extends Producto {

    private Categoria categoria;     

    public Articulo(String nombre, double peso, double precio, Categoria categoria) { 
        super(nombre, peso, precio);        
        this.categoria = categoria;  
    }

    public Categoria getCategoria() { // Getter categoría
        return categoria;
    }

    public void setCategoria(Categoria categoria) { // Setter categoría
        this.categoria = categoria;
    }
    
    @Override
    public String toString() {          
        return super.toString() + ", categoria=" + (categoria != null ? categoria.getNombre() : "Sin categoría");
    }


}
