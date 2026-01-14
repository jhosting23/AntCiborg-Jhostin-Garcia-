package GJBusinessComponent.GJEntities;

public class GJCoordenadaUK {
    private String  gjGeoposicion;
    private String  gjTipoArsenal;
    private Boolean gjAccion;

    public GJCoordenadaUK(String gjGeoposicion, String gjTipoArsenal, Boolean gjAccion) {
        this.gjGeoposicion = gjGeoposicion;
        this.gjTipoArsenal = gjTipoArsenal;
        this.gjAccion = gjAccion;
    }
    
    public String getGjGeoposicion() {
        return gjGeoposicion;
    }

    public void setGjGeoposicion(String gjGeoposicion) {
        this.gjGeoposicion = gjGeoposicion;
    }

    public String getGjTipoArsenal() {
        return gjTipoArsenal;
    }

    public void setGjTipoArsenal(String gjTipoArsenal) {
        this.gjTipoArsenal = gjTipoArsenal;
    }

    public Boolean getGjAccion() {
        return gjAccion;
    }

    public void setGjAccion(Boolean gjAccion) {
        this.gjAccion = gjAccion;
    }

    @Override
    public String toString(){
        return getClass().getName()
        + "\n gjGeoposicion    : "+ getGjGeoposicion()
        + "\n gjTipoArsenal    : "+ getGjTipoArsenal()
        + "\n gjAccion         : "+ getGjAccion();
    }
}
