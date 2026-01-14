package GJInfrastructureComponent;

import java.io.ObjectInputFilter.Config;
import java.net.URL;

public abstract class GJAppConfig {
    public static final String DATABASE = "jdbc:sqlite:src\\GJstorage\\GJDataBase\\gjantcyborg.sqlite";
    public static final String DATAFILE = "src\\GJstorage\\GJDataFile\\jhostin_garcia.csv";
    public static final String LOGFILE  = "src\\GJstorage\\GJLogs\\GJAppErrors.log";
    public static final URL URL_LOGO    = Config.class.getResource("/GUI/Resource/Logo.png");

    private GJAppConfig() {}
}
