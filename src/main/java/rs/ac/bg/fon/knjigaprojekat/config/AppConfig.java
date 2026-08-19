/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat.config;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import rs.ac.bg.fon.knjigaprojekat.repository.KnjigaRepository;
import rs.ac.bg.fon.knjigaprojekat.service.KnjigaService;
import rs.ac.bg.fon.knjigaprojekat.service.impl.KnjigaServiceImpl;

/**
 *
 * @author admin
 */
@ComponentScan(basePackages = ("rs.ac.bg.fon.knjigaprojekat"))
public class AppConfig {
    
    @Bean("emf")
    public EntityManagerFactory getEntityManagerFactory(){
        return Persistence.createEntityManagerFactory("NjtPU");
    }
    
    @Bean("jpa-service")
    public KnjigaService getJpaKnjigaService(@Qualifier("jpa-repo")KnjigaRepository repo){
        return new KnjigaServiceImpl(repo);
    }
    
    @Bean("spring-service")
    public KnjigaService getSpringKnjigaService(@Qualifier("spring-repo")KnjigaRepository repo){
        return new KnjigaServiceImpl(repo);
    }
    
    @Bean
    public DataSource getSource(){
        DriverManagerDataSource source = new DriverManagerDataSource();
        source.setUrl("jdbc:mysql://localhost:3306/micinzadatak");
        source.setUsername("root");
        source.setPassword("");
        return source;
    }
    
    @Bean("jdbc")
    public JdbcTemplate getJdbcTemplate(DataSource dataSource){
        return new JdbcTemplate(dataSource);
    }

 
}
