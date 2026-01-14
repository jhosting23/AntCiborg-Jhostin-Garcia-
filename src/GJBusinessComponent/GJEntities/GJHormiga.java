package GJBusinessComponent.GJEntities;

import GJBusinessComponent.GJInterface.GJIHormiga;

public abstract class GJHormiga implements GJIHormiga {

    
    protected int gjIdHormiga;
    protected String gjTipo;    
    
    public GJHormiga() {
        this.gjIdHormiga = 0;
        this.gjTipo = "Generica";
    }
    
    public int getGjIdHormiga() {
        return gjIdHormiga;
    }

    public String getGjTipo() {
        return gjTipo;
    }
    
    @Override
    public boolean gjComer(GJAlimento gjAlimento) {
        
        return gjAlimento != null;
    }

    // toString para depuración
    @Override
    public String toString() {
        return getClass().getName() 
             + "\n gjIdHormiga: " + gjIdHormiga
             + "\n gjTipo     : " + gjTipo;
    }
}