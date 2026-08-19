/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat.dto;

import rs.ac.bg.fon.knjigaprojekat.domain.Izdavac;
import rs.ac.bg.fon.knjigaprojekat.domain.Pisac;

/**
 *
 * @author admin
 */
public class KnjigaDto {
    
    private Long knjigaId;
    private String naziv;
    private Long godinaIzdanja;
    private Long tiraz;
    private Pisac pisac;
    private Izdavac izdavac;

    public KnjigaDto() {
    }

    public KnjigaDto(Long knjigaId, String naziv, Long godinaIzdanja, Long tiraz, Pisac pisac, Izdavac izdavac) {
        this.knjigaId = knjigaId;
        this.naziv = naziv;
        this.godinaIzdanja = godinaIzdanja;
        this.tiraz = tiraz;
        this.pisac = pisac;
        this.izdavac = izdavac;
    }

    public Long getKnjigaId() {
        return knjigaId;
    }

    public void setKnjigaId(Long knjigaId) {
        this.knjigaId = knjigaId;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public Long getGodinaIzdanja() {
        return godinaIzdanja;
    }

    public void setGodinaIzdanja(Long godinaIzdanja) {
        this.godinaIzdanja = godinaIzdanja;
    }

    public Long getTiraz() {
        return tiraz;
    }

    public void setTiraz(Long tiraz) {
        this.tiraz = tiraz;
    }

    public Pisac getPisac() {
        return pisac;
    }

    public void setPisac(Pisac pisac) {
        this.pisac = pisac;
    }

    public Izdavac getIzdavac() {
        return izdavac;
    }

    public void setIzdavac(Izdavac izdavac) {
        this.izdavac = izdavac;
    }

    @Override
    public String toString() {
        return "KnjigaDto{" + "knjigaId=" + knjigaId + ", naziv=" + naziv + ", godinaIzdanja=" + godinaIzdanja + ", tiraz=" + tiraz + ", pisac=" + pisac + ", izdavac=" + izdavac + '}';
    }
    
    
    
    
    
}
