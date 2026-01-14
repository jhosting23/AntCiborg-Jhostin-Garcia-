package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJAntCiberDronDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJAntCiberDronDAO extends GJDataHelperSQLiteDAO<GJAntCiberDronDTO> {
    public GJAntCiberDronDAO() throws GJAppException {
        super(GJAntCiberDronDTO.class, "AntCiberDron", "IdAntCiberDron");
    }
}
