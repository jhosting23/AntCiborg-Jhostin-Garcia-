package GJDataAccessComponent.GJDAOs;
import GJDataAccessComponent.GJDTOs.GJSexoDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJSexoDAO extends GJDataHelperSQLiteDAO<GJSexoDTO>{
     public GJSexoDAO() throws GJAppException {
        super(GJSexoDTO.class, "Sexo", "IdSexo");
    }
}

