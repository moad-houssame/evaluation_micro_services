package ma.projet.classes;

import javax.persistence.*;

@Entity
public class LigneCommande {
    @EmbeddedId
    private LigneCommandeId id;

    @ManyToOne
    @JoinColumn(name = "produitId", insertable = false, updatable = false)
    private Produit produit;

    @ManyToOne
    @JoinColumn(name = "commandeId", insertable = false, updatable = false)
    private Commande commande;

    private int quantite;

    public LigneCommande() {
    }

    public LigneCommande(Produit produit, Commande commande, int quantite) {
        this.id = new LigneCommandeId(produit.getId(), commande.getId());
        this.produit = produit;
        this.commande = commande;
        this.quantite = quantite;
    }

    public LigneCommandeId getId() {
        return id;
    }

    public void setId(LigneCommandeId id) {
        this.id = id;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}
