/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat.converter;

import rs.ac.bg.fon.knjigaprojekat.domain.Knjiga;
import rs.ac.bg.fon.knjigaprojekat.dto.KnjigaDto;

/**
 *
 * @author admin
 */
public interface KnjigaConverter {
    
    Knjiga toEntity(KnjigaDto knjigaDto);
    KnjigaDto toDto(Knjiga knjiga);
    
}
