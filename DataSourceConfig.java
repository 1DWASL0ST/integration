import org.apache.camel.BindToRegistry;
import org.postgresql.ds.PGSimpleDataSource;
import javax.sql.DataSource;

public class DataSourceConfig {
    @BindToRegistry("dataSource")
    public static DataSource dataSource() {
        PGSimpleDataSource ds = new PGSimpleDataSource();
        ds.setUrl("jdbc:postgresql://localhost:5433/history");
        ds.setUser("postgres");
        ds.setPassword("postgres");
        return ds;
    }
}