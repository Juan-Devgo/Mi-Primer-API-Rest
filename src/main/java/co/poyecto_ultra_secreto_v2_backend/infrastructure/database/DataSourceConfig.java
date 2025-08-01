// La siguiente clase sirve para configurar el DataSource manualmente, sin embargo, ya se configura
// automáticamente en resources.application.properties.
//
// NO ELIMINAR: Esta clase puede servir como ayuda si se necesita conectar dos o más bases de datos manualmente.
//
// package co.poyecto_ultra_secreto_v2_backend.infrastructure.database;
//
//import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
//import org.springframework.boot.context.properties.ConfigurationProperties;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import javax.sql.DataSource;
//
//@Configuration
//public class DataSourceConfig {
//
//    @Bean("postgresProperties")
//    @ConfigurationProperties(prefix = "spring.datasource")
//    public DataSourceProperties getPostgresProperties() {
//        return new DataSourceProperties();
//    }
//
//    @Bean("postgresDataSource")
//    public DataSource getPostgresDataSource() {
//        DataSourceProperties postgresProperties = getPostgresProperties();
//        return postgresProperties.initializeDataSourceBuilder()
//                .build();
//    }
//}