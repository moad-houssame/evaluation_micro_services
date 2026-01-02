package ma.projet.service;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class EmployeService implements IDao<Employe> {
    @Override
    public boolean create(Employe o) {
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
    public boolean delete(Employe o) {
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
    public boolean update(Employe o) {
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
    public Employe findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employe e = null;
        try {
            e = session.get(Employe.class, id);
        } finally {
            session.close();
        }
        return e;
    }

    @Override
    public List<Employe> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employe> employes = null;
        try {
            employes = session.createQuery("from Employe").list();
        } finally {
            session.close();
        }
        return employes;
    }

    public List<EmployeTache> getTachesRealisees(int employeId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<EmployeTache> taches = null;
        try {
            Query q = session.createQuery("from EmployeTache et where et.employe.id = :empId");
            q.setParameter("empId", employeId);
            taches = q.list();
        } finally {
            session.close();
        }
        return taches;
    }

    public List<Projet> getProjetsGeres(int employeId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Projet> projets = null;
        try {
            Query q = session.createQuery("from Projet p where p.employe.id = :empId");
            q.setParameter("empId", employeId);
            projets = q.list();
        } finally {
            session.close();
        }
        return projets;
    }
}
