package ma.projet.classes;

import java.io.Serializable;
import javax.persistence.Embeddable;

@Embeddable
public class LigneCommandeId implements Serializable {
    private int produitId;
    private int commandeId;

    public LigneCommandeId() {
    }

    public LigneCommandeId(int produitId, int commandeId) {
        this.produitId = produitId;
        this.commandeId = commandeId;
    }

    public int getProduitId() {
        return produitId;
    }

    public void setProduitId(int produitId) {
        this.produitId = produitId;
    }

    public int getCommandeId() {
        return commandeId;
    }

    public void setCommandeId(int commandeId) {
        this.commandeId = commandeId;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
