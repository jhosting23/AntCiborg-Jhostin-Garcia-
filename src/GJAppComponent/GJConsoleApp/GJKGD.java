package GJAppComponent.GJConsoleApp;

public class GJKGD {
private String GJCedula;
    private String GJnombre;
    
    public GJKGD(String GJCedula, String GJnombre) {
        this.GJCedula = GJCedula;
        this.GJnombre = GJnombre;
    }
    public String getGJCedula() {
        return GJCedula;
    }
    public void setGJCedula(String GJCedula) {
        this.GJCedula = GJCedula;
    }
    public String getGJnombre() {
        return GJnombre;
    }
    public void setGJnombre(String GJnombre) {
        this.GJnombre = GJnombre;
    }
    
    public void show(){
        System.out.println("[+] Alumno:");
        System.out.println(getGJCedula() + " | " + getGJnombre());
    }

    @Override
    public String toString(){
        return getClass().getName()
        + "\n GJCedula    : "+ getGJCedula()
        + "\n GJnombre    : "+ getGJnombre();
    }
}
