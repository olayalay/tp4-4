package entities;

import javax.persistence.*;

@Entity
@Table(name = "machines")
public class Machine {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_machine")
    private Long id;
    
    @Column(name = "reference", unique = true, nullable = false)
    private String reference;
    
    @Column(name = "marque", nullable = false)
    private String marque;
    
    @Column(name = "prix")
    private Double prix;
    
    // Relation Many-to-One avec Salle
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_salle")
    private Salle salle;
    
    // Constructeurs
    public Machine() {
    }
    
    public Machine(String reference, String marque, Double prix) {
        this.reference = reference;
        this.marque = marque;
        this.prix = prix;
    }
    
    public Machine(String reference, String marque, Double prix, Salle salle) {
        this.reference = reference;
        this.marque = marque;
        this.prix = prix;
        this.salle = salle;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getReference() {
        return reference;
    }
    
    public void setReference(String reference) {
        this.reference = reference;
    }
    
    public String getMarque() {
        return marque;
    }
    
    public void setMarque(String marque) {
        this.marque = marque;
    }
    
    public Double getPrix() {
        return prix;
    }
    
    public void setPrix(Double prix) {
        this.prix = prix;
    }
    
    public Salle getSalle() {
        return salle;
    }
    
    public void setSalle(Salle salle) {
        this.salle = salle;
    }
    
    @Override
    public String toString() {
        return "Machine{" +
                "id=" + id +
                ", reference='" + reference + '\'' +
                ", marque='" + marque + '\'' +
                ", prix=" + prix +
                ", salle=" + (salle != null ? salle.getCode() : "Aucune") +
                '}';
    }
}
