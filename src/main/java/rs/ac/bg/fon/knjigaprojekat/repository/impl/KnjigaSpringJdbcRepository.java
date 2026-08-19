/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat.repository.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import rs.ac.bg.fon.knjigaprojekat.domain.Knjiga;
import rs.ac.bg.fon.knjigaprojekat.repository.KnjigaRepository;

/**
 *
 * @author admin
 */
@Repository("spring-repo")
public class KnjigaSpringJdbcRepository implements KnjigaRepository{

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public KnjigaSpringJdbcRepository(@Qualifier("jdbcTemplate")JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    
    
    @Override
    public Knjiga save(Knjiga knjiga) {
        String upit = "INSERT INTO KNJIGA(KNJIGA_ID, GODINA_IZDANJA, TIRAZ, PISAC_ID,IZDAVAC_ID, NAZIV) VALUES(?,?,?,?,?,?)";
        jdbcTemplate.update(upit,
                knjiga.getKnjigaId(),
                knjiga.getGodinaIzdanja(),
                knjiga.getTiraz(),
                knjiga.getPisac().getPisacId(),
                knjiga.getIzdavac().getIzdavacId());
        return knjiga;
    }

    @Override
    public void delete(Knjiga knjiga) {
        String upit = "DELETE FROM KNJIGA WHERE KNJIGA_ID = ?";
        jdbcTemplate.update(upit, knjiga.getKnjigaId());
    }

    
}
