package entity;

public class Prenda {
    private int id;
    private String nombre;
    private String categoria;
    private String talla;
    private String color;
    private double precio;
    private int stock;
    private boolean activa;

    public Prenda() {
        this.activa = true;
    }

    public Prenda(int id, String nombre, String categoria, String talla, String color, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.talla = talla;
        this.color = color;
        this.precio = precio;
        this.stock = stock;
        this.activa = true;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    
    public String getTalla() { return talla; }
    public void setTalla(String talla) { this.talla = talla; }
    
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    
    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    @Override
    public String toString() {
        return String.format("ID: %d | %s | %s | Talla: %s | Color: %s | $%.2f | Stock: %d",
                id, nombre, categoria, talla, color, precio, stock);
    }
}

