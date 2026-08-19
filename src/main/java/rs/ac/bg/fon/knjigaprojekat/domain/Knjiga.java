/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat.domain;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author admin
 */
@Entity
@Table(name = "knjiga")
@NamedQueries({
    @NamedQuery(name = "Knjiga.findAll", query = "SELECT k FROM Knjiga k"),
    @NamedQuery(name = "Knjiga.findByKnjigaId", query = "SELECT k FROM Knjiga k WHERE k.knjigaId = :knjigaId"),
    @NamedQuery(name = "Knjiga.findByGodinaIzdanja", query = "SELECT k FROM Knjiga k WHERE k.godinaIzdanja = :godinaIzdanja"),
    @NamedQuery(name = "Knjiga.findByTiraz", query = "SELECT k FROM Knjiga k WHERE k.tiraz = :tiraz"),
    @NamedQuery(name = "Knjiga.findByNaziv", query = "SELECT k FROM Knjiga k WHERE k.naziv = :naziv")})
public class Knjiga implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "knjiga_id")
    private Long knjigaId;
    @Basic(optional = false)
    @Column(name = "godinaIzdanja")
    private long godinaIzdanja;
    @Basic(optional = false)
    @Column(name = "tiraz")
    private long tiraz;
    @Basic(optional = false)
    @Column(name = "naziv")
    private String naziv;
    @JoinColumn(name = "izdavac_id", referencedColumnName = "izdavac_id")
    @ManyToOne(optional = false)
    private Izdavac izdavac;
    @JoinColumn(name = "pisac_id", referencedColumnName = "pisac_id")
    @ManyToOne(optional = false)
    private Pisac pisac;

    public Knjiga() {
    }

    public Knjiga(Long knjigaId) {
        this.knjigaId = knjigaId;
    }

    public Knjiga(Long knjigaId, long godinaIzdanja, long tiraz, String naziv) {
        this.knjigaId = knjigaId;
        this.godinaIzdanja = godinaIzdanja;
        this.tiraz = tiraz;
        this.naziv = naziv;
    }

    public Knjiga(Long knjigaId, long godinaIzdanja, long tiraz, String naziv, Izdavac izdavac, Pisac pisac) {
        this.knjigaId = knjigaId;
        this.godinaIzdanja = godinaIzdanja;
        this.tiraz = tiraz;
        this.naziv = naziv;
        this.izdavac = izdavac;
        this.pisac = pisac;
    }

    
    public Long getKnjigaId() {
        return knjigaId;
    }

    public void setKnjigaId(Long knjigaId) {
        this.knjigaId = knjigaId;
    }

    public long getGodinaIzdanja() {
        return godinaIzdanja;
    }

    public void setGodinaIzdanja(long godinaIzdanja) {
        this.godinaIzdanja = godinaIzdanja;
    }

    public long getTiraz() {
        return tiraz;
    }

    public void setTiraz(long tiraz) {
        this.tiraz = tiraz;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public Izdavac getIzdavac() {
        return izdavac;
    }

    public void setIzdavac(Izdavac izdavac) {
        this.izdavac = izdavac;
    }

    public Pisac getPisac() {
        return pisac;
    }

    public void setPisac(Pisac pisacId) {
        this.pisac = pisacId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (knjigaId != null ? knjigaId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Knjiga)) {
            return false;
        }
        Knjiga other = (Knjiga) object;
        if ((this.knjigaId == null && other.knjigaId != null) || (this.knjigaId != null && !this.knjigaId.equals(other.knjigaId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "rs.ac.bg.fon.knjigaprojekat.Knjiga[ knjigaId=" + knjigaId + " ]";
    }
    
}
