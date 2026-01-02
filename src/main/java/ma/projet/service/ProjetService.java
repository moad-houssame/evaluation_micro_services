package ma.projet.service;

import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ProjetService implements IDao<Projet> {
    @Override
    public boolean create(Projet o) {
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
    public boolean delete(Projet o) {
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
    public boolean update(Projet o) {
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
    public Projet findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Projet p = null;
        try {
            p = session.get(Projet.class, id);
        } finally {
            session.close();
        }
        return p;
    }

    @Override
    public List<Projet> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Projet> projets = null;
        try {
            projets = session.createQuery("from Projet").list();
        } finally {
            session.close();
        }
        return projets;
    }

    public List<Tache> getTachesPlanifiees(int projetId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = null;
        try {
            Query q = session.createQuery("from Tache t where t.projet.id = :pId");
            q.setParameter("pId", projetId);
            taches = q.list();
        } finally {
            session.close();
        }
        return taches;
    }

    public List<EmployeTache> getTachesRealisees(int projetId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<EmployeTache> taches = null;
        try {
            // Taches realised in a project: EmployeTache -> Tache -> Projet
            Query q = session.createQuery("from EmployeTache et where et.tache.projet.id = :pId");
            q.setParameter("pId", projetId);
            taches = q.list();
        } finally {
            session.close();
        }
        return taches;
    }

}
