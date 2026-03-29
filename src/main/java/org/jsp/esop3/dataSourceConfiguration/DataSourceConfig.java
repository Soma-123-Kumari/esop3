package org.jsp.esop3.dataSourceConfiguration;

 import com.zaxxer.hikari.HikariConfig;
 import com.zaxxer.hikari.HikariDataSource;
 import org.springframework.context.annotation.Bean;
  import org.springframework.context.annotation.Configuration;
  import org.springframework.orm.jpa.JpaTransactionManager;
  import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
   import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

   import javax.sql.DataSource;


    @Configuration
    public class DataSourceConfig {

//        @Bean
//        public DataSource getdataSource() {
//          HikariConfig hikariConfig = new HikariConfig();
//            HikariDataSource dataSource = new HikariDataSource();
//            dataSource.setJdbcUrl(System.getenv("jdbc:mysql://localhost:3306/exp_config"));
//            dataSource.setUsername(System.getenv("root"));
//            dataSource.setPassword(System.getenv("root@123"));
//            dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
//            return new HikariDataSource(new HikariConfig());
//        }

        @Bean
        public DataSource dataSource() {
            HikariConfig hikariConfig = new HikariConfig();

            hikariConfig.setJdbcUrl(System.getenv("DB_URL"));
            hikariConfig.setUsername(System.getenv("DB_USERNAME"));
            hikariConfig.setPassword(System.getenv("DB_PASSWORD"));
            hikariConfig.setDriverClassName("com.mysql.cj.jdbc.Driver");

            return new HikariDataSource(hikariConfig);
        }

        @Bean(name = "entityManagerFactory")
        public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
            LocalContainerEntityManagerFactoryBean emf =
                    new LocalContainerEntityManagerFactoryBean();
            emf.setDataSource(dataSource());
            emf.setPackagesToScan("org.jsp.esop3.entity");
            emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
            return emf;
        }

        @Bean
        public JpaTransactionManager transactionManager() {
            JpaTransactionManager txManager = new JpaTransactionManager();
            txManager.setEntityManagerFactory(entityManagerFactory().getObject());
            return txManager;
        }
    }

