package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJHormigaDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJHormigaDAO extends GJDataHelperSQLiteDAO<GJHormigaDTO> {
    
    public GJHormigaDAO() throws GJAppException {
        super(GJHormigaDTO.class, "Hormiga", "IdHormiga");
    }
}
