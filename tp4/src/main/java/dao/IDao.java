package dao;

import java.util.List;

/**
 * Interface générique pour les opérations CRUD sur les entités
 * @param <T> Type de l'entité
 * @param <ID> Type de l'identifiant
 */
public interface IDao<T, ID> {
    
    /**
     * Créer une nouvelle entité
     * @param entity L'entité à créer
     * @return L'entité créée avec son ID
     */
    T create(T entity);
    
    /**
     * Récupérer une entité par son ID
     * @param id L'identifiant de l'entité
     * @return L'entité trouvée ou null
     */
    T findById(ID id);
    
    /**
     * Récupérer toutes les entités
     * @return Liste de toutes les entités
     */
    List<T> findAll();
    
    /**
     * Mettre à jour une entité existante
     * @param entity L'entité à mettre à jour
     * @return L'entité mise à jour
     */
    T update(T entity);
    
    /**
     * Supprimer une entité par son ID
     * @param id L'identifiant de l'entité à supprimer
     * @return true si supprimée avec succès, false sinon
     */
    boolean delete(ID id);
    
    /**
     * Supprimer une entité
     * @param entity L'entité à supprimer
     * @return true si supprimée avec succès, false sinon
     */
    boolean delete(T entity);
    
    /**
     * Compter le nombre total d'entités
     * @return Le nombre d'entités
     */
    long count();
}
