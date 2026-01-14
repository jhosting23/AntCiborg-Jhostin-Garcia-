package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJHormigaTipoDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJHormigaTipoDAO extends GJDataHelperSQLiteDAO<GJHormigaTipoDTO> {
    public GJHormigaTipoDAO() throws GJAppException {
        super(GJHormigaTipoDTO.class, "HormigaTipo", "IdHormigaTipo");
    }
}
