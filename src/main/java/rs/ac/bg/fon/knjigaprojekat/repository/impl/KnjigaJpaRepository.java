/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat.repository.impl;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
import rs.ac.bg.fon.knjigaprojekat.domain.Knjiga;
import rs.ac.bg.fon.knjigaprojekat.repository.KnjigaRepository;

/**
 *
 * @author admin
 * 
 * 
 */
@Repository("jpa-repo")
public class KnjigaJpaRepository implements KnjigaRepository{

    private EntityManagerFactory emf;

    @Autowired
    public KnjigaJpaRepository(@Qualifier("emf")EntityManagerFactory emf) {
        this.emf = emf;
    }
    
    
    @Override
    public Knjiga save(Knjiga knjiga) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(knjiga);
        em.getTransaction().commit();
        em.close();
        return knjiga;
        
    }

    @Override
    public void delete(Knjiga knjiga) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.remove(em.merge(knjiga));
        em.getTransaction().commit();
        em.close();
    }
    
    
    
}
