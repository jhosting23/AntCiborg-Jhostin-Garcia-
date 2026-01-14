package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJEstadoDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJEstadoDAO extends GJDataHelperSQLiteDAO<GJEstadoDTO> {
    public GJEstadoDAO() throws GJAppException {
        super(GJEstadoDTO.class, "Estado", "IdEstado");
    }
}
