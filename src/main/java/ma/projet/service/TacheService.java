package ma.projet.service;

import ma.projet.classes.EmployeTache;
import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class TacheService implements IDao<Tache> {
    @Override
    public boolean create(Tache o) {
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
    public boolean delete(Tache o) {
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
    public boolean update(Tache o) {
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
    public Tache findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Tache t = null;
        try {
            t = session.get(Tache.class, id);
        } finally {
            session.close();
        }
        return t;
    }

    @Override
    public List<Tache> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = null;
        try {
            taches = session.createQuery("from Tache").list();
        } finally {
            session.close();
        }
        return taches;
    }

    public List<Tache> findPrixSuperieur1000() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = null;
        try {
            taches = session.createNamedQuery("Tache.findPrixSuperieur1000").list();
        } finally {
            session.close();
        }
        return taches;
    }

    public List<EmployeTache> findRealiseBetweenDates(Date d1, Date d2) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<EmployeTache> taches = null;
        try {
            Query q = session
                    .createQuery("from EmployeTache et where et.dateDebutReelle >= :d1 and et.dateFinReelle <= :d2");
            q.setParameter("d1", d1);
            q.setParameter("d2", d2);
            taches = q.list();
        } finally {
            session.close();
        }
        return taches;
    }
}
