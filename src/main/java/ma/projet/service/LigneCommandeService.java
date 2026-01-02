package ma.projet.service;

import ma.projet.classes.LigneCommande;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class LigneCommandeService implements IDao<LigneCommande> {
    @Override
    public boolean create(LigneCommande o) {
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
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean delete(LigneCommande o) {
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
    public boolean update(LigneCommande o) {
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
    public LigneCommande findById(int id) {
        // Not implemented because composite key
        return null;
    }

    @Override
    public List<LigneCommande> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<LigneCommande> ligneCommandes = null;
        try {
            ligneCommandes = session.createQuery("from LigneCommande").list();
        } finally {
            session.close();
        }
        return ligneCommandes;
    }

    public List<LigneCommande> findByCommande(int commandeId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<LigneCommande> ligneCommandes = null;
        try {
            ligneCommandes = session.createQuery("from LigneCommande lc where lc.id.commandeId = :id")
                    .setParameter("id", commandeId).list();
        } finally {
            session.close();
        }
        return ligneCommandes;
    }
}
