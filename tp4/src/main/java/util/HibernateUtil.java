package util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 * Classe utilitaire pour la gestion des sessions Hibernate
 */
public class HibernateUtil {
    
    private static SessionFactory sessionFactory;
    private static StandardServiceRegistry registry;
    
    /**
     * Initialise la SessionFactory Hibernate
     * @return SessionFactory configurée
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                // Création du registre de services
                registry = new StandardServiceRegistryBuilder()
                        .configure() // Charge hibernate.cfg.xml
                        .build();
                
                // Création de la SessionFactory
                sessionFactory = new MetadataSources(registry)
                        .buildMetadata()
                        .buildSessionFactory();
                
                System.out.println("SessionFactory Hibernate initialisée avec succès");
                
            } catch (Exception e) {
                System.err.println("Erreur lors de l'initialisation de la SessionFactory : " + e.getMessage());
                e.printStackTrace();
                
                // Nettoyage en cas d'erreur
                if (registry != null) {
                    StandardServiceRegistryBuilder.destroy(registry);
                }
                throw new RuntimeException("Impossible d'initialiser Hibernate", e);
            }
        }
        return sessionFactory;
    }
    
    /**
     * Ferme la SessionFactory et nettoie les ressources
     */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            sessionFactory = null;
        }
        
        if (registry != null) {
            StandardServiceRegistryBuilder.destroy(registry);
            registry = null;
        }
        
        System.out.println("SessionFactory Hibernate fermée");
    }
    
    /**
     * Vérifie si la SessionFactory est initialisée
     * @return true si initialisée, false sinon
     */
    public static boolean isInitialized() {
        return sessionFactory != null && !sessionFactory.isClosed();
    }
}
