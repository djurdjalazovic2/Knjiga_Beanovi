/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat.domain;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author admin
 */
@Entity
@Table(name = "pisac")
@NamedQueries({
    @NamedQuery(name = "Pisac.findAll", query = "SELECT p FROM Pisac p"),
    @NamedQuery(name = "Pisac.findByPisacId", query = "SELECT p FROM Pisac p WHERE p.pisacId = :pisacId"),
    @NamedQuery(name = "Pisac.findByIme", query = "SELECT p FROM Pisac p WHERE p.ime = :ime"),
    @NamedQuery(name = "Pisac.findByPrezime", query = "SELECT p FROM Pisac p WHERE p.prezime = :prezime"),
    @NamedQuery(name = "Pisac.findByGodiste", query = "SELECT p FROM Pisac p WHERE p.godiste = :godiste")})
public class Pisac implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "pisac_id")
    private Long pisacId;
    @Basic(optional = false)
    @Column(name = "ime")
    private String ime;
    @Basic(optional = false)
    @Column(name = "prezime")
    private String prezime;
    @Basic(optional = false)
    @Column(name = "godiste")
    private long godiste;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pisacId")
    private Collection<Knjiga> knjigaCollection;

    public Pisac() {
    }

    public Pisac(Long pisacId) {
        this.pisacId = pisacId;
    }

    public Pisac(Long pisacId, String ime, String prezime, long godiste) {
        this.pisacId = pisacId;
        this.ime = ime;
        this.prezime = prezime;
        this.godiste = godiste;
    }

    public Long getPisacId() {
        return pisacId;
    }

    public void setPisacId(Long pisacId) {
        this.pisacId = pisacId;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public long getGodiste() {
        return godiste;
    }

    public void setGodiste(long godiste) {
        this.godiste = godiste;
    }

    public Collection<Knjiga> getKnjigaCollection() {
        return knjigaCollection;
    }

    public void setKnjigaCollection(Collection<Knjiga> knjigaCollection) {
        this.knjigaCollection = knjigaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pisacId != null ? pisacId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Pisac)) {
            return false;
        }
        Pisac other = (Pisac) object;
        if ((this.pisacId == null && other.pisacId != null) || (this.pisacId != null && !this.pisacId.equals(other.pisacId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "rs.ac.bg.fon.knjigaprojekat.Pisac[ pisacId=" + pisacId + " ]";
    }
    
}
