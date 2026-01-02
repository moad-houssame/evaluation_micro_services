package ma.projet.service;

import ma.projet.classes.Produit;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ProduitService implements IDao<Produit> {
    @Override
    public boolean create(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean delete(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.delete(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean update(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public Produit findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Produit p = null;
        try {
            p = session.get(Produit.class, id);
        } finally {
            session.close();
        }
        return p;
    }

    @Override
    public List<Produit> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = null;
        try {
            produits = session.createQuery("from Produit").list();
        } finally {
            session.close();
        }
        return produits;
    }

    public List<Produit> findByCategorie(int categorieId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = null;
        try {
            String hql = "SELECT p FROM Produit p WHERE p.categorie.id = :cId";
            Query query = session.createQuery(hql);
            query.setParameter("cId", categorieId);
            produits = query.list();
        } finally {
            session.close();
        }
        return produits;
    }

    public List<Produit> findOrderedBetweenDates(Date d1, Date d2) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = null;
        try {
            String hql = "SELECT distinct lc.produit FROM LigneCommande lc WHERE lc.commande.date BETWEEN :d1 AND :d2";
            Query query = session.createQuery(hql);
            query.setParameter("d1", d1);
            query.setParameter("d2", d2);
            produits = query.list();
        } finally {
            session.close();
        }
        return produits;
    }

    public List<Produit> findPrixSuperieur100() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = null;
        try {
            produits = session.createNamedQuery("Produit.findPriceGreaterThan100").list();
        } finally {
            session.close();
        }
        return produits;
    }
}
