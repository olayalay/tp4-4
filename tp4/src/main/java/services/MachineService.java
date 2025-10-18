package services;

import dao.IDao;
import entities.Machine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.List;

/**
 * Service pour la gestion des machines
 */
public class MachineService implements IDao<Machine, Long> {
    
    private final SessionFactory sessionFactory;
    
    public MachineService() {
        this.sessionFactory = HibernateUtil.getSessionFactory();
    }
    
    @Override
    public Machine create(Machine machine) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.save(machine);
            transaction.commit();
            System.out.println("Machine créée avec succès : " + machine);
            return machine;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Erreur lors de la création de la machine : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la création de la machine", e);
        }
    }
    
    @Override
    public Machine findById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            Machine machine = session.get(Machine.class, id);
            if (machine != null) {
                System.out.println("Machine trouvée : " + machine);
            } else {
                System.out.println("Aucune machine trouvée avec l'ID : " + id);
            }
            return machine;
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche de la machine : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la recherche de la machine", e);
        }
    }
    
    @Override
    public List<Machine> findAll() {
        try (Session session = sessionFactory.openSession()) {
            Query<Machine> query = session.createQuery("FROM Machine", Machine.class);
            List<Machine> machines = query.list();
            System.out.println("Nombre de machines trouvées : " + machines.size());
            return machines;
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche de toutes les machines : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la recherche des machines", e);
        }
    }
    
    @Override
    public Machine update(Machine machine) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.update(machine);
            transaction.commit();
            System.out.println("Machine mise à jour avec succès : " + machine);
            return machine;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Erreur lors de la mise à jour de la machine : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la mise à jour de la machine", e);
        }
    }
    
    @Override
    public boolean delete(Long id) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Machine machine = session.get(Machine.class, id);
            if (machine != null) {
                session.delete(machine);
                transaction.commit();
                System.out.println("Machine supprimée avec succès (ID: " + id + ")");
                return true;
            } else {
                transaction.rollback();
                System.out.println("Aucune machine trouvée avec l'ID : " + id);
                return false;
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Erreur lors de la suppression de la machine : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la suppression de la machine", e);
        }
    }
    
    @Override
    public boolean delete(Machine machine) {
        return delete(machine.getId());
    }
    
    @Override
    public long count() {
        try (Session session = sessionFactory.openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(*) FROM Machine", Long.class);
            Long count = query.uniqueResult();
            System.out.println("Nombre total de machines : " + count);
            return count != null ? count : 0;
        } catch (Exception e) {
            System.err.println("Erreur lors du comptage des machines : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors du comptage des machines", e);
        }
    }
    
    /**
     * Recherche une machine par sa référence
     * @param reference La référence de la machine
     * @return La machine trouvée ou null
     */
    public Machine findByReference(String reference) {
        try (Session session = sessionFactory.openSession()) {
            Query<Machine> query = session.createQuery("FROM Machine WHERE reference = :reference", Machine.class);
            query.setParameter("reference", reference);
            Machine machine = query.uniqueResult();
            if (machine != null) {
                System.out.println("Machine trouvée par référence : " + machine);
            } else {
                System.out.println("Aucune machine trouvée avec la référence : " + reference);
            }
            return machine;
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche par référence : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la recherche par référence", e);
        }
    }
    
    /**
     * Recherche des machines par marque
     * @param marque La marque des machines
     * @return Liste des machines de la marque spécifiée
     */
    public List<Machine> findByMarque(String marque) {
        try (Session session = sessionFactory.openSession()) {
            Query<Machine> query = session.createQuery("FROM Machine WHERE marque = :marque", Machine.class);
            query.setParameter("marque", marque);
            List<Machine> machines = query.list();
            System.out.println("Nombre de machines de marque '" + marque + "' trouvées : " + machines.size());
            return machines;
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche par marque : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la recherche par marque", e);
        }
    }
    
    /**
     * Recherche des machines par salle
     * @param salleId L'ID de la salle
     * @return Liste des machines dans la salle spécifiée
     */
    public List<Machine> findBySalle(Long salleId) {
        try (Session session = sessionFactory.openSession()) {
            Query<Machine> query = session.createQuery("FROM Machine WHERE salle.id = :salleId", Machine.class);
            query.setParameter("salleId", salleId);
            List<Machine> machines = query.list();
            System.out.println("Nombre de machines dans la salle ID " + salleId + " : " + machines.size());
            return machines;
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche par salle : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la recherche par salle", e);
        }
    }
    
    /**
     * Recherche des machines dans une fourchette de prix
     * @param prixMin Prix minimum
     * @param prixMax Prix maximum
     * @return Liste des machines dans la fourchette de prix
     */
    public List<Machine> findByPrixRange(Double prixMin, Double prixMax) {
        try (Session session = sessionFactory.openSession()) {
            Query<Machine> query = session.createQuery(
                "FROM Machine WHERE prix >= :prixMin AND prix <= :prixMax", Machine.class);
            query.setParameter("prixMin", prixMin);
            query.setParameter("prixMax", prixMax);
            List<Machine> machines = query.list();
            System.out.println("Nombre de machines entre " + prixMin + " et " + prixMax + " : " + machines.size());
            return machines;
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche par fourchette de prix : " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la recherche par fourchette de prix", e);
        }
    }
}
