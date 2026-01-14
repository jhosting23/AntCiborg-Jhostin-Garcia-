package GJBusinessComponent.GJEntities;

public abstract class GJAlimento {
    
 
    protected String gjTipo; 

    
    public GJAlimento(String gjTipo) {
        this.gjTipo = gjTipo;
    }

     public String getGjTipo() {
            return gjTipo;
        }

    @Override
    public String toString() {
        return getClass().getName() + " Tipo: " + gjTipo;
    }
}
