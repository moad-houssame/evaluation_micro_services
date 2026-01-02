package ma.projet.service;

import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class HommeService implements IDao<Homme> {
    @Override
    public boolean create(Homme o) {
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
    public boolean delete(Homme o) {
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
    public boolean update(Homme o) {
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
    public Homme findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Homme h = null;
        try {
            h = session.get(Homme.class, id);
        } finally {
            session.close();
        }
        return h;
    }

    @Override
    public List<Homme> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Homme> hommes = null;
        try {
            hommes = session.createQuery("from Homme").list();
        } finally {
            session.close();
        }
        return hommes;
    }

    // Afficher les épouses d'un homme entre deux dates
    // This is vague. Is it wives he married between two dates? Or currently married
    // between two dates?
    // Assuming "Mariages started between two dates"
    public void afficherEpousesEntreDates(int hommeId, Date d1, Date d2) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query q = session.createQuery("from Mariage m where m.homme.id = :hId and m.dateDebut BETWEEN :d1 AND :d2");
            q.setParameter("hId", hommeId);
            q.setParameter("d1", d1);
            q.setParameter("d2", d2);
            List<Mariage> mariages = q.list();
            System.out.println("Epouses de l'homme (ID " + hommeId + ") entre " + d1 + " et " + d2 + " :");
            for (Mariage m : mariages) {
                System.out.println(m.getFemme());
            }
        } finally {
            session.close();
        }
    }
}
