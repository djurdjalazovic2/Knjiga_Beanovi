/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat.service;


import rs.ac.bg.fon.knjigaprojekat.dto.KnjigaDto;
import rs.ac.bg.fon.knjigaprojekat.exceptions.BookDoesntExistException;
import rs.ac.bg.fon.knjigaprojekat.exceptions.BookExistsException;

/**
 *
 * @author admin
 */
public interface KnjigaService {
    KnjigaDto save(KnjigaDto knjiga) throws BookExistsException;
    void delete(KnjigaDto knjiga) throws BookDoesntExistException;
    
}
