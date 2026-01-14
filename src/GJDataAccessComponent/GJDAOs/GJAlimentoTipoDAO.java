package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJAlimentoTipoDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJAlimentoTipoDAO extends GJDataHelperSQLiteDAO<GJAlimentoTipoDTO> {
    public GJAlimentoTipoDAO() throws GJAppException {
        super(GJAlimentoTipoDTO.class, "AlimentoTipo", "IdAlimentoTipo");
    }
}
