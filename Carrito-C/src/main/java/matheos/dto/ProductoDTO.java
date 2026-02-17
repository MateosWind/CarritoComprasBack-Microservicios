package matheos.dto;

public class ProductoDTO {
    private String codigo;
    private String nombre;
    private String marca;
    private Double precioIndividual;
    
    public ProductoDTO() {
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
