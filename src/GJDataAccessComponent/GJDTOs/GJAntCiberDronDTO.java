package GJDataAccessComponent.GJDTOs;

public class GJAntCiberDronDTO {
    private Integer IdAntCiberDron;
    private Integer IdHormiga;
    private String  Serie;
    private String  Estado;
    private String  FechaCreacion;
    private String  FechaModifica;
    
    public GJAntCiberDronDTO() {
        
     }

    public GJAntCiberDronDTO(Integer idAntCiberDron, Integer idHormiga, String serie, String estado,
            String fechaCreacion, String fechaModifica) {
        IdAntCiberDron = idAntCiberDron;
        IdHormiga = idHormiga;
        Serie = serie;
        Estado = estado;
        FechaCreacion = fechaCreacion;
        FechaModifica = fechaModifica;
    }

    public Integer getIdAntCiberDron() {
        return IdAntCiberDron;
    }

    public void setIdAntCiberDron(Integer idAntCiberDron) {
        IdAntCiberDron = idAntCiberDron;
    }

    public Integer getIdHormiga() {
        return IdHormiga;
    }

    public void setIdHormiga(Integer idHormiga) {
        IdHormiga = idHormiga;
    }

    public String getSerie() {
        return Serie;
    }

    public void setSerie(String serie) {
        Serie = serie;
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
        + "\n IdAntCiberDron: " + getIdAntCiberDron()
        + "\n IdHormiga     : " + getIdHormiga()
        + "\n Serie         : " + getSerie()
        + "\n Estado        : " + getEstado()
        + "\n FechaCreacion : " + getFechaCreacion()
        + "\n FechaModifica : " + getFechaModifica()
        + "\n -----------------------------------------";
    }
}
