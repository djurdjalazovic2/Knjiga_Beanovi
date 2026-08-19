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
@Table(name = "izdavac")
@NamedQueries({
    @NamedQuery(name = "Izdavac.findAll", query = "SELECT i FROM Izdavac i"),
    @NamedQuery(name = "Izdavac.findByIzdavacId", query = "SELECT i FROM Izdavac i WHERE i.izdavacId = :izdavacId"),
    @NamedQuery(name = "Izdavac.findByNaziv", query = "SELECT i FROM Izdavac i WHERE i.naziv = :naziv"),
    @NamedQuery(name = "Izdavac.findByPib", query = "SELECT i FROM Izdavac i WHERE i.pib = :pib")})
public class Izdavac implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "izdavac_id")
    private Long izdavacId;
    @Basic(optional = false)
    @Column(name = "naziv")
    private String naziv;
    @Basic(optional = false)
    @Column(name = "pib")
    private String pib;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "izdavacId")
    private Collection<Knjiga> knjigaCollection;

    public Izdavac() {
    }

    public Izdavac(Long izdavacId) {
        this.izdavacId = izdavacId;
    }

    public Izdavac(Long izdavacId, String naziv, String pib) {
        this.izdavacId = izdavacId;
        this.naziv = naziv;
        this.pib = pib;
    }

    public Long getIzdavacId() {
        return izdavacId;
    }

    public void setIzdavacId(Long izdavacId) {
        this.izdavacId = izdavacId;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getPib() {
        return pib;
    }

    public void setPib(String pib) {
        this.pib = pib;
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
        hash += (izdavacId != null ? izdavacId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Izdavac)) {
            return false;
        }
        Izdavac other = (Izdavac) object;
        if ((this.izdavacId == null && other.izdavacId != null) || (this.izdavacId != null && !this.izdavacId.equals(other.izdavacId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "rs.ac.bg.fon.knjigaprojekat.Izdavac[ izdavacId=" + izdavacId + " ]";
    }
    
}
