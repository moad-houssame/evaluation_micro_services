package ma.projet.beans;

import javax.persistence.*;
import java.util.List;

@Entity
@NamedQuery(name = "Femme.findMarriedTwiceOrMore", query = "SELECT f FROM Femme f WHERE size(f.mariages) >= 2")
public class Femme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    private String prenom;

    @OneToMany(mappedBy = "femme")
    private List<Mariage> mariages;

    public Femme() {
    }

    public Femme(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public List<Mariage> getMariages() {
        return mariages;
    }

    public void setMariages(List<Mariage> mariages) {
        this.mariages = mariages;
    }

    @Override
    public String toString() {
        return "Femme [id=" + id + ", nom=" + nom + ", prenom=" + prenom + "]";
    }
}
