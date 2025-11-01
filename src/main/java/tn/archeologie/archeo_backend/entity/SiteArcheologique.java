package tn.archeologie.archeo_backend.entity;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "sites_archeologiques")
public class SiteArcheologique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String localisation;
    private String description;
    private Date dateDecouverte;
    private boolean possedeMusee;
    private double prixEntree;
    private String imageUrl;

    // Relation avec les commentaires
    @OneToMany(mappedBy = "site", cascade = CascadeType.ALL)
    private List<Commentaire> commentaires;

    // Relation avec les avis
    @OneToMany(mappedBy = "site", cascade = CascadeType.ALL)
    private List<Avis> avis;

    // Relation avec les réservations
    @OneToMany(mappedBy = "site", cascade = CascadeType.ALL)
    private List<Reservation> reservations;

    public SiteArcheologique() {}

    // Getters et setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getLocalisation() {
        return localisation;
    }

    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDateDecouverte() {
        return dateDecouverte;
    }

    public void setDateDecouverte(Date dateDecouverte) {
        this.dateDecouverte = dateDecouverte;
    }

    public boolean isPossedeMusee() {
        return possedeMusee;
    }

    public void setPossedeMusee(boolean possedeMusee) {
        this.possedeMusee = possedeMusee;
    }

    public double getPrixEntree() {
        return prixEntree;
    }

    public void setPrixEntree(double prixEntree) {
        this.prixEntree = prixEntree;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public List<Commentaire> getCommentaires() {
        return commentaires;
    }

    public void setCommentaires(List<Commentaire> commentaires) {
        this.commentaires = commentaires;
    }

    public List<Avis> getAvis() {
        return avis;
    }

    public void setAvis(List<Avis> avis) {
        this.avis = avis;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }
}
