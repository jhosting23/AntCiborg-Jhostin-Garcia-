package GJDataAccessComponent.GJInterfaces;

import GJInfrastructureComponent.GJAppException;
import java.util.List;
public interface GJIDataHelperSQLiteDAO<T> {
    List<T> readAll()            throws GJAppException;
    T       readBy (Integer id)  throws GJAppException;
    boolean create (T entity)    throws GJAppException;
    boolean update (T entity)    throws GJAppException;
    boolean delete (Integer id)  throws GJAppException;
    Integer getMaxReg()          throws GJAppException;
}
