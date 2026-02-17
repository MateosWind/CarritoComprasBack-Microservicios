package matheos.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class Producto {
    
    @Id
    @Column(name = "codigo", nullable = false, unique = true)
    private String codigo;
    
    @Column(name = "nombre", nullable = false)
    private String nombre;
    
    @Column(name = "marca", nullable = false)
    private String marca;
    
    @Column(name = "precio_individual", nullable = false)
    private Double precioIndividual;
    
    public Producto() {
    }
    
    public Producto(String codigo, String nombre, String marca, Double precioIndividual) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.precioIndividual = precioIndividual;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public Double getPrecioIndividual() {
        return precioIndividual;
    }
    
    public void setPrecioIndividual(Double precioIndividual) {
        this.precioIndividual = precioIndividual;
    }
}