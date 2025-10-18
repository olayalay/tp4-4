package services;

import dao.IDao;
import entities.Salle;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.List;

/**
 * Service pour la gestion des salles
 */
public class SalleService implements IDao<Salle, Long> {
    
    private final SessionFactory sessionFactory;
    
    public SalleService() {
        this.sessionFactory = HibernateUtil.getSessionFactory();
    }
    
    @Override
    public Salle create(Salle salle) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.save(salle);
            transaction.commit();
            System.out.println("Salle créée avec succès : " + salle);
            return salle;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Erreur lors de la création de la salle : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la création de la salle", e);
        }
    }
    
    @Override
    public Salle findById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            Salle salle = session.get(Salle.class, id);
            if (salle != null) {
                System.out.println("Salle trouvée : " + salle);
            } else {
                System.out.println("Aucune salle trouvée avec l'ID : " + id);
            }
            return salle;
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche de la salle : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la recherche de la salle", e);
        }
    }
    
    @Override
    public List<Salle> findAll() {
        try (Session session = sessionFactory.openSession()) {
            Query<Salle> query = session.createQuery("FROM Salle", Salle.class);
            List<Salle> salles = query.list();
            System.out.println("Nombre de salles trouvées : " + salles.size());
            return salles;
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche de toutes les salles : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la recherche des salles", e);
        }
    }
    
    @Override
    public Salle update(Salle salle) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.update(salle);
            transaction.commit();
            System.out.println("Salle mise à jour avec succès : " + salle);
            return salle;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Erreur lors de la mise à jour de la salle : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la mise à jour de la salle", e);
        }
    }
    
    @Override
    public boolean delete(Long id) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Salle salle = session.get(Salle.class, id);
            if (salle != null) {
                session.delete(salle);
                transaction.commit();
                System.out.println("Salle supprimée avec succès (ID: " + id + ")");
                return true;
            } else {
                transaction.rollback();
                System.out.println("Aucune salle trouvée avec l'ID : " + id);
                return false;
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Erreur lors de la suppression de la salle : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la suppression de la salle", e);
        }
    }
    
    @Override
    public boolean delete(Salle salle) {
        return delete(salle.getId());
    }
    
    @Override
    public long count() {
        try (Session session = sessionFactory.openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(*) FROM Salle", Long.class);
            Long count = query.uniqueResult();
            System.out.println("Nombre total de salles : " + count);
            return count != null ? count : 0;
        } catch (Exception e) {
            System.err.println("Erreur lors du comptage des salles : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors du comptage des salles", e);
        }
    }
    
    /**
     * Recherche une salle par son code
     * @param code Le code de la salle
     * @return La salle trouvée ou null
     */
    public Salle findByCode(String code) {
        try (Session session = sessionFactory.openSession()) {
            Query<Salle> query = session.createQuery("FROM Salle WHERE code = :code", Salle.class);
            query.setParameter("code", code);
            Salle salle = query.uniqueResult();
            if (salle != null) {
                System.out.println("Salle trouvée par code : " + salle);
            } else {
                System.out.println("Aucune salle trouvée avec le code : " + code);
            }
            return salle;
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche par code : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la recherche par code", e);
        }
    }
    
    /**
     * Recherche des salles par type
     * @param type Le type de salle
     * @return Liste des salles du type spécifié
     */
    public List<Salle> findByType(String type) {
        try (Session session = sessionFactory.openSession()) {
            Query<Salle> query = session.createQuery("FROM Salle WHERE type = :type", Salle.class);
            query.setParameter("type", type);
            List<Salle> salles = query.list();
            System.out.println("Nombre de salles de type '" + type + "' trouvées : " + salles.size());
            return salles;
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche par type : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la recherche par type", e);
        }
    }
}
