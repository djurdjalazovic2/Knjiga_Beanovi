/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat.repository;

import rs.ac.bg.fon.knjigaprojekat.domain.Knjiga;

/**
 *
 * @author admin
 */
public interface KnjigaRepository {
    
    Knjiga save(Knjiga knjiga);
    void delete(Knjiga knjiga);
    
}
