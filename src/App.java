


public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        //new GJSistemaRuso().gjStart();

//try {

//PRUEBAS DEL DAO Y DTOS
        //GJAlimentoTipoDAO alimentoTipoDAO = new GJAlimentoTipoDAO();
       // for (GJAlimentoTipoDTO dto : alimentoTipoDAO.readAll()) {
            //System.out.println(dto.toString());
        //}  
        //GJSexoDAO da = new GJSexoDAO();
        //for (GJSexoDTO dto : da.readAll()) {
            //System.out.println(dto.toString());
        //}

       // } catch (Exception e) {
            //e.printStackTrace();
        //}

/*LEER UN SOLO DOCUEMNTOD E LA BASE DE DATOS  

GJAlimentoTipoDAO da= new GJAlimentoTipoDAO();
GJAlimentoTipoDTO odto= da.readBy(1);
odto.setNombre("CARNE");
odto.setDescripcion("TIPO DE ALIMENTO CARNE");
da.update(odto);

for (GJAlimentoTipoDTO dto : da.readAll()) {
    System.out.println(dto.toString());
}
*/

    }

}
