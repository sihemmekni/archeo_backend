package tn.archeologie.archeo_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "avis")
public class Avis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relation avec l'utilisateur qui a donné l'avis
    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateur;

    // Relation avec le site archéologique
    @ManyToOne
    @JoinColumn(name = "site_id")
    private SiteArcheologique site;

    public Avis() {}

    // Getters et setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public SiteArcheologique getSite() {
        return site;
    }

    public void setSite(SiteArcheologique site) {
        this.site = site;
    }
}
