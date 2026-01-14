package GJDataAccessComponent.GJDTOs;

public class GJHormigaTipoDTO {
    private Integer IdHormigaTipo;
    private String  Nombre;
    private String  Descripcion;
    private String  Estado;
    private String  FechaCreacion;
    private String  FechaModifica;

    public GJHormigaTipoDTO() {

     }
    public GJHormigaTipoDTO(Integer idHormigaTipo, String nombre, String descripcion, String estado,
            String fechaCreacion, String fechaModifica) {
        IdHormigaTipo = idHormigaTipo;
        Nombre = nombre;
        Descripcion = descripcion;
        Estado = estado;
        FechaCreacion = fechaCreacion;
        FechaModifica = fechaModifica;
    }
    
    public Integer getIdHormigaTipo() {
        return IdHormigaTipo;
    }
    public void setIdHormigaTipo(Integer idHormigaTipo) {
        IdHormigaTipo = idHormigaTipo;
    }
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public String getDescripcion() {
        return Descripcion;
    }
    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }
    public String getEstado() {
        return Estado;
    }
    public void setEstado(String estado) {
        Estado = estado;
    }
    public String getFechaCreacion() {
        return FechaCreacion;
    }
    public void setFechaCreacion(String fechaCreacion) {
        FechaCreacion = fechaCreacion;
    }
    public String getFechaModifica() {
        return FechaModifica;
    }
    public void setFechaModifica(String fechaModifica) {
        FechaModifica = fechaModifica;
    }
    @Override
    public String toString() {
        return getClass().getName()
        + "\n IdHormigaTipo: " + getIdHormigaTipo()
        + "\n Nombre       : " + getNombre()
        + "\n Descripcion  : " + getDescripcion()
        + "\n Estado       : " + getEstado()
        + "\n FechaCreacion: " + getFechaCreacion()
        + "\n FechaModifica: " + getFechaModifica()
        + "\n -----------------------------------------";
    }
}
