// La siguiente clase sirve para configurar el EntityManager y el TransactionManager manualmente, sin
// embargo, ya se configura automáticamente en resources.application.properties.
//
// NO ELIMINAR: Esta clase puede servir como ayuda si se necesita conectar dos o más bases de datos manualmente.
//
//package co.poyecto_ultra_secreto_v2_backend.infrastructure.database;
//
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
//import org.springframework.orm.jpa.JpaTransactionManager;
//import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
//import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
//import org.springframework.transaction.annotation.EnableTransactionManagement;
//
//import javax.sql.DataSource;
//import java.util.Objects;
//import java.util.Properties;
//
//@Configuration
//@EnableJpaRepositories(
//        basePackages = "co.poyecto_ultra_secreto_v2_backend.infrastructure.persistence.repository",
//        entityManagerFactoryRef = "postgresqlEMF",
//        transactionManagerRef = "postgresqlTrxManger"
//)
//@EnableTransactionManagement
//public class PostgresqlJPAConfig {
//
//    private static final String ENTITIES_PACKAGE = "co.poyecto_ultra_secreto_v2_backend.infrastructure.entity";
//    private static final String PERSISTENCE_UNIT = "postgresql";
//
//
//    @Bean("postgresqlEMF")
//    public LocalContainerEntityManagerFactoryBean getLocalContainerEntityManagerFactoryBean(
//            @Qualifier("postgresDataSource") DataSource postgresqlDS) {
//
//        LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
//        emf.setDataSource(postgresqlDS);
//        emf.setPackagesToScan(ENTITIES_PACKAGE);
//        emf.setPersistenceUnitName(PERSISTENCE_UNIT);
//        emf.setJpaVendorAdapter(createJpaVendorAdapter());
//        emf.setJpaProperties(createHibernateProperties());
//
//        return emf;
//    }
//
//    @Bean("postgresqlTrxManger")
//    public JpaTransactionManager getJpaTransactionManager(
//            @Qualifier("postgresqlEMF") LocalContainerEntityManagerFactoryBean postgresqlEMF) {
//        return new JpaTransactionManager(Objects.requireNonNull(postgresqlEMF.getObject()));
//    }
//
//    /**
//     * Método encargado de crear el adaptador JPA
//     * **/
//    private HibernateJpaVendorAdapter createJpaVendorAdapter() {
//        HibernateJpaVendorAdapter adapter = new HibernateJpaVendorAdapter();
//        adapter.setShowSql(true);
//        adapter.setGenerateDdl(false);
//
//        return adapter;
//    }
//
//    /**
//     * Método encargado de crear las propiedades de Hibernate
//     * **/
//    private Properties createHibernateProperties() {
//        Properties properties = new Properties();
//        properties.setProperty("hibernate.hbm2ddl.auto", "validate");
//        properties.setProperty("hibernate.show_sql", "true");
//        properties.setProperty("hibernate.format_sql", "true");
//        return properties;
//    }
//}