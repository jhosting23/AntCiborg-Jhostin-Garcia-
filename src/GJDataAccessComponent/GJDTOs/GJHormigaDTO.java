package GJDataAccessComponent.GJDTOs;

public class GJHormigaDTO {
    private Integer IdHormiga      ;
    private Integer IdHormigaTipo  ;
    private Integer IdSexo         ;
    private Integer IdEstado       ;
    private String  Nombre         ;
    private String  Descripcion    ;
    private String  FechaCreacion  ;
    private String  FechaModifica  ;

    public GJHormigaDTO() {
    }

    public Integer getIdHormiga() {
        return IdHormiga;
    }

    public void setIdHormiga(Integer idHormiga) {
        IdHormiga = idHormiga;
    }

    public Integer getIdHormigaTipo() {
        return IdHormigaTipo;
    }

    public void setIdHormigaTipo(Integer idHormigaTipo) {
        IdHormigaTipo = idHormigaTipo;
    }

    public Integer getIdSexo() {
        return IdSexo;
    }

    public void setIdSexo(Integer idSexo) {
        IdSexo = idSexo;
    }

    public Integer getIdEstado() {
        return IdEstado;
    }

    public void setIdEstado(Integer idEstado) {
        IdEstado = idEstado;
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
        + "\n IdHormiga    : " + getIdHormiga()
        + "\n IdHormigaTipo: " + getIdHormigaTipo()
        + "\n IdSexo       : " + getIdSexo()
        + "\n IdEstado     : " + getIdEstado()
        + "\n Nombre       : " + getNombre()
        + "\n Descripcion  : " + getDescripcion()
        + "\n FechaCreacion: " + getFechaCreacion()
        + "\n FechaModifica: " + getFechaModifica()
        + "\n -----------------------------------------";
    }
}
