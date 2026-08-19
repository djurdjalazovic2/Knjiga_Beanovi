/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import rs.ac.bg.fon.knjigaprojekat.converter.ConverterImpl;
import rs.ac.bg.fon.knjigaprojekat.domain.Knjiga;
import rs.ac.bg.fon.knjigaprojekat.dto.KnjigaDto;
import rs.ac.bg.fon.knjigaprojekat.exceptions.BookDoesntExistException;
import rs.ac.bg.fon.knjigaprojekat.exceptions.BookExistsException;
import rs.ac.bg.fon.knjigaprojekat.repository.KnjigaRepository;
import rs.ac.bg.fon.knjigaprojekat.service.KnjigaService;

/**
 *
 * @author admin
 */
public class KnjigaServiceImpl implements KnjigaService {

    private KnjigaRepository repo;
    @Autowired
    private ConverterImpl conv;

    @Autowired
    public KnjigaServiceImpl(KnjigaRepository repo) {
        this.repo = repo;
        
    }

    @Override
    public KnjigaDto save(KnjigaDto knjiga) throws BookExistsException {
        if(knjiga.getKnjigaId()!=null)
            throw new BookExistsException("Knjiga vec postoji");
        else{
            Knjiga k = conv.toEntity(knjiga);
            repo.save(k);
            return knjiga;
        }
    }

    @Override
    public void delete(KnjigaDto knjiga) throws BookDoesntExistException {
        if(knjiga.getKnjigaId()==null)
            throw new BookDoesntExistException("Knjiga ne postoji");
        else{
            Knjiga k = conv.toEntity(knjiga);
            repo.delete(k);
        }
    }

}
