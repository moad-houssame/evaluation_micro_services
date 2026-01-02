package ma.projet.service;

import ma.projet.beans.Femme;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;

import java.util.Date;
import java.util.List;

public class FemmeService implements IDao<Femme> {
    @Override
    public boolean create(Femme o) {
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
    public boolean delete(Femme o) {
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
    public boolean update(Femme o) {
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
    public Femme findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Femme f = null;
        try {
            f = session.get(Femme.class, id);
        } finally {
            session.close();
        }
        return f;
    }

    @Override
    public List<Femme> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Femme> femmes = null;
        try {
            femmes = session.createQuery("from Femme").list();
        } finally {
            session.close();
        }
        return femmes;
    }

    // Requête native : Nombre d'enfants d'une femme entre deux dates
    // Assuming counting children from marriages that started between dates
    public int countEnfantsEntreDates(int femmeId, Date d1, Date d2) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String sql = "SELECT SUM(numberOfChildren) FROM Mariage WHERE femmeId = :fId AND dateDebut BETWEEN :d1 AND :d2";
            NativeQuery q = session.createNativeQuery(sql);
            q.setParameter("fId", femmeId);
            q.setParameter("d1", d1);
            q.setParameter("d2", d2);

            Object result = q.uniqueResult(); // Sum returns Double/BigDec usually
            if (result != null) {
                return ((Number) result).intValue();
            }
            return 0;
        } finally {
            session.close();
        }
    }

    // Requête nommée : Femmes mariées au moins 2 fois
    public List<Femme> findMarriedTwiceOrMore() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createNamedQuery("Femme.findMarriedTwiceOrMore").list();
        } finally {
            session.close();
        }
    }
}
