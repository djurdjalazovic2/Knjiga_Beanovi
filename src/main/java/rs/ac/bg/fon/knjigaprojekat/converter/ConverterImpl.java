/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat.converter;

import rs.ac.bg.fon.knjigaprojekat.domain.Knjiga;
import rs.ac.bg.fon.knjigaprojekat.dto.KnjigaDto;

/**
 *
 * @author admin
 */
public class ConverterImpl implements KnjigaConverter {

    @Override
    public Knjiga toEntity(KnjigaDto knjigaDto) {
        Knjiga k = new Knjiga(knjigaDto.getKnjigaId(),
                knjigaDto.getGodinaIzdanja(),
                knjigaDto.getTiraz(),
                knjigaDto.getNaziv(),
                knjigaDto.getIzdavac(),
                knjigaDto.getPisac());
        return k;
    }

    @Override
    public KnjigaDto toDto(Knjiga knjiga) {
        KnjigaDto dto = new KnjigaDto(knjiga.getKnjigaId(),
                knjiga.getNaziv(),
                knjiga.getGodinaIzdanja(),
                knjiga.getTiraz(),
                knjiga.getPisac(),
                knjiga.getIzdavac());

        return dto;
    }

}
