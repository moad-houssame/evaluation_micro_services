package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommande;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestEx1 {
    public static void main(String[] args) throws ParseException {
        // Services
        CategorieService catService = new CategorieService();
        ProduitService prodService = new ProduitService();
        CommandeService cmdService = new CommandeService();
        LigneCommandeService lcService = new LigneCommandeService();

        // 1. Create Categories
        Categorie c1 = new Categorie("INFO", "Informatique");
        Categorie c2 = new Categorie("BUR", "Bureautique");
        catService.create(c1);
        catService.create(c2);

        // 2. Create Products
        Produit p1 = new Produit("ES12", 120, new Date(), c1);
        Produit p2 = new Produit("ZR85", 100, new Date(), c1);
        Produit p3 = new Produit("EE85", 200, new Date(), c2);
        prodService.create(p1);
        prodService.create(p2);
        prodService.create(p3);

        // 3. Create Commandes
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Commande cmd1 = new Commande(sdf.parse("2023-03-14"));
        cmdService.create(cmd1);

        // 4. Create LigneCommandes
        lcService.create(new LigneCommande(p1, cmd1, 7));
        lcService.create(new LigneCommande(p2, cmd1, 14));
        lcService.create(new LigneCommande(p3, cmd1, 5));

        // Test Requirement 1: Afficher la liste des produits par catégorie
        System.out.println("--- Produits par Categorie (INFO) ---");
        for (Produit p : prodService.findByCategorie(c1.getId())) {
            System.out.println(p);
        }

        // Test Requirement 2: Afficher les produits commandés entre deux dates
        System.out.println("\n--- Produits commandés entre 2023-01-01 et 2023-12-31 ---");
        for (Produit p : prodService.findOrderedBetweenDates(sdf.parse("2023-01-01"), sdf.parse("2023-12-31"))) {
            System.out.println(p);
        }

        // Test Requirement 3: Produits dans une commande donnée (Exemple d'affichage)
        System.out.println("\n--- Details Commande 1 ---");
        Commande c = cmdService.findById(cmd1.getId());
        if (c != null) {
            System.out.println("Commande : " + c.getId() + " Date : " + sdf.format(c.getDate()));
            System.out.println("Liste des produits :");
            System.out.println("Reference\tPrix\tQuantite");
            for (LigneCommande lc : lcService.findByCommande(c.getId())) {
                System.out.println(lc.getProduit().getReference() + "\t\t" + lc.getProduit().getPrix() + " DH\t"
                        + lc.getQuantite());
            }
        }

        // Test Requirement 4: Produits dont le prix > 100
        System.out.println("\n--- Produits prix > 100 DH ---");
        for (Produit p : prodService.findPrixSuperieur100()) {
            System.out.println(p);
        }
    }
}
